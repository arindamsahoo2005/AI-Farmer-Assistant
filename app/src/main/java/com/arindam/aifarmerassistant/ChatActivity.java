package com.arindam.aifarmerassistant;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.speech.tts.TextToSpeech;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.arindam.aifarmerassistant.ChatAdapter;
import com.arindam.aifarmerassistant.ChatMessage;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.Chip;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import android.graphics.Bitmap;
import androidx.activity.result.contract.ActivityResultContracts;
import android.widget.ImageView;
import android.view.View;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import android.net.Uri;
import android.provider.MediaStore;
import android.graphics.Bitmap;
import android.os.Build;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;

import java.io.IOException;
import com.arindam.aifarmerassistant.model.DiseaseReport;

import org.json.JSONObject;
import org.json.JSONException;
import com.arindam.aifarmerassistant.database.DiseaseHistory;
import com.arindam.aifarmerassistant.database.HistoryRepository;
import com.arindam.aifarmerassistant.ChatAdapter;
import com.arindam.aifarmerassistant.ChatMessage;

public class ChatActivity extends BaseActivity
        implements TextToSpeech.OnInitListener {

    private RecyclerView recyclerChat;
    private TextInputEditText edtMessage;
    private MaterialButton btnSend;
    private HistoryRepository historyRepository;

    private ImageButton btnVoice;
    private ImageButton btnCamera;
    private ImageView imgPreview;
    private ImageButton btnGallery;

    private ActivityResultLauncher<String> galleryLauncher;

    private static final int CAMERA_PERMISSION_CODE = 101;

    private TextToSpeech textToSpeech;
    private Bitmap capturedImage;

    private ChatAdapter adapter;
    private final ArrayList<String> conversationHistory = new ArrayList<>();

    private static final int MAX_HISTORY = 10;
    private List<ChatMessage> chatList;
    private final ActivityResultLauncher<Intent> speechLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {

                        if (result.getResultCode() == RESULT_OK
                                && result.getData() != null) {

                            ArrayList<String> results =
                                    result.getData().getStringArrayListExtra(
                                            RecognizerIntent.EXTRA_RESULTS);

                            if (results != null && !results.isEmpty()) {

                                // Put spoken text into the input box
                                edtMessage.setText(results.get(0));

                            } else {

                                Toast.makeText(
                                        ChatActivity.this,
                                        "No speech detected",
                                        Toast.LENGTH_SHORT
                                ).show();

                            }

                        }

                    });
    private final ActivityResultLauncher<Void> cameraLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.TakePicturePreview(),
                    bitmap -> {

                        if (bitmap != null) {

                            capturedImage = bitmap;

                            imgPreview.setVisibility(View.VISIBLE);
                            imgPreview.setImageBitmap(bitmap);

                            String base64Image = bitmapToBase64(bitmap);

                            Toast.makeText(
                                    ChatActivity.this,
                                    "Image Ready for AI",
                                    Toast.LENGTH_SHORT
                            ).show();
                            analyzeCropImage();


                        } else {

                            Toast.makeText(
                                    ChatActivity.this,
                                    "Camera Cancelled",
                                    Toast.LENGTH_SHORT
                            ).show();

                        }
                    });



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        LocaleHelper.applyLanguage(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        // Initialize Views
        recyclerChat = findViewById(R.id.recyclerChat);
        edtMessage = findViewById(R.id.edtMessage);
        btnSend = findViewById(R.id.btnSend);
        btnVoice = findViewById(R.id.btnVoice);
        btnCamera = findViewById(R.id.btnCamera);
        imgPreview = findViewById(R.id.imgPreview);
        btnGallery = findViewById(R.id.btnGallery);

        Chip chipWeather = findViewById(R.id.chipWeather);
        Chip chipDisease = findViewById(R.id.chipDisease);
        Chip chipFertilizer = findViewById(R.id.chipFertilizer);
        Chip chipMarket = findViewById(R.id.chipMarket);

        chipWeather.setOnClickListener(v -> setSuggestion("What weather conditions are best for my crop today?"));
        chipDisease.setOnClickListener(v -> setSuggestion("How can I identify and prevent crop diseases?"));
        chipFertilizer.setOnClickListener(v -> setSuggestion("What fertilizer should I use for my crop?"));
        chipMarket.setOnClickListener(v -> setSuggestion("How can I improve my crop selling price?"));

        // Initialize RecyclerView
        chatList = new ArrayList<>();
        adapter = new ChatAdapter(chatList);

        recyclerChat.setLayoutManager(new LinearLayoutManager(this));
        recyclerChat.setAdapter(adapter);

        // Initialize Text-to-Speech
        textToSpeech = new TextToSpeech(this, this);
        historyRepository = new HistoryRepository(this);
        galleryLauncher =
                registerForActivityResult(
                        new ActivityResultContracts.GetContent(),
                        uri -> {

                            if (uri != null) {

                                try {

                                    Bitmap bitmap;

                                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                                        bitmap = android.graphics.ImageDecoder.decodeBitmap(
                                                android.graphics.ImageDecoder.createSource(
                                                        getContentResolver(),
                                                        uri));
                                    } else {
                                        bitmap = MediaStore.Images.Media.getBitmap(
                                                getContentResolver(),
                                                uri);
                                    }

                                    capturedImage = bitmap;

                                    imgPreview.setVisibility(View.VISIBLE);
                                    imgPreview.setImageBitmap(bitmap);

                                    analyzeCropImage();

                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            }
                        });

        // Voice Button
        btnVoice.setOnClickListener(v -> startVoiceRecognition());

        // Camera Button
        btnCamera.setOnClickListener(v -> checkCameraPermission());
        btnGallery.setOnClickListener(v -> galleryLauncher.launch("image/*"));

        // Send Button
        btnSend.setOnClickListener(v -> {

            String message = edtMessage.getText().toString().trim();

            if (message.isEmpty()) {
                edtMessage.setError("Enter your question");
                return;
            }

            // Show user message
            chatList.add(new ChatMessage(message, true));
            conversationHistory.add("User: " + message);

            if (conversationHistory.size() > MAX_HISTORY) {
                conversationHistory.remove(0);
            }
            adapter.notifyItemInserted(chatList.size() - 1);
            recyclerChat.smoothScrollToPosition(chatList.size() - 1);

            edtMessage.setText("");

            // Send to Gemini
            ChatMessage typing =
                    new ChatMessage("🤖 AI is typing...", false);


            chatList.add(typing);

            adapter.notifyItemInserted(chatList.size() - 1);


            adapter.notifyItemInserted(chatList.size() - 1);

            recyclerChat.smoothScrollToPosition(chatList.size() - 1);
            new android.os.Handler().postDelayed(() -> {
                askGemini(message);
            }, 1000);   // Show typing for 1 second

        });
    }

    private void setSuggestion(String text) {
        edtMessage.setText(text);
        edtMessage.setSelection(edtMessage.length());
        edtMessage.requestFocus();
    }

    private void askGemini(String prompt) {
        StringBuilder fullPrompt = new StringBuilder();

        fullPrompt.append(
                "You are an AI Farmer Assistant.\n\n" +
                        "Remember previous messages.\n" +
                        "Continue the conversation naturally.\n\n" +
                        "Conversation:\n"
        );

        for (String msg : conversationHistory) {
            fullPrompt.append(msg).append("\n");
        }

        fullPrompt.append("\nCurrent User Message:\n");
        fullPrompt.append(prompt);
        GeminiPart part = new GeminiPart(
                fullPrompt.toString()
        );



        GeminiContent content =
                new GeminiContent(Collections.singletonList(part));

        GeminiRequest request =
                new GeminiRequest(Collections.singletonList(content));

        GeminiService service =
                RetrofitGeminiClient.getClient();

        service.generateContent(GeminiApi.API_KEY, request)
                .enqueue(new Callback<GeminiResponse>() {

                    @Override
                    public void onResponse(

                            @NonNull Call<GeminiResponse> call,
                            @NonNull Response<GeminiResponse> response) {

                        if (response.isSuccessful()
                                && response.body() != null
                                && response.body().getCandidates() != null
                                && !response.body().getCandidates().isEmpty()) {

                            String answer =
                                    response.body()
                                            .getCandidates()
                                            .get(0)
                                            .getContent()
                                            .getParts()
                                            .get(0)
                                            .getText();
                            if (!chatList.isEmpty()) {

                                ChatMessage last =
                                        chatList.get(chatList.size() - 1);

                                if (last.getMessage().equals("🤖 AI is typing...")) {

                                    chatList.remove(chatList.size() - 1);

                                    adapter.notifyItemRemoved(chatList.size());

                                }

                            }

                            // Add AI response

                            // Add normal AI response
                            chatList.add(new ChatMessage(answer, false));
                            conversationHistory.add("Assistant: " + answer);

                            if (conversationHistory.size() > MAX_HISTORY) {
                                conversationHistory.remove(0);
                            }

                            adapter.notifyItemInserted(chatList.size() - 1);
                            recyclerChat.smoothScrollToPosition(chatList.size() - 1);

                            if (textToSpeech != null) {
                                textToSpeech.speak(
                                        answer,
                                        TextToSpeech.QUEUE_FLUSH,
                                        null,
                                        "AI_RESPONSE"
                                );
                            }

                        } else {

                            String error = "Unknown Error";

                            try {
                                if (response.code() == 503) {

                                    chatList.add(new ChatMessage(
                                            "🤖 AI server is currently busy.\n\n"
                                                    + "Please try again in a few minutes.\n\n"
                                                    + "You can continue using offline features.",
                                            false));

                                } else if (response.code() == 401) {

                                    chatList.add(new ChatMessage(
                                            "❌ Invalid Gemini API Key.",
                                            false));

                                } else if (response.code() == 429) {

                                    chatList.add(new ChatMessage(
                                            "⚠ Too many requests.\nPlease wait a moment and try again.",
                                            false));

                                } else {

                                    String errormessage = "Unknown Error";

                                    try {
                                        if (response.errorBody() != null) {
                                            errormessage = response.errorBody().string();
                                        }
                                    } catch (Exception ignored) {
                                    }

                                    chatList.add(new ChatMessage(
                                            "❌ Error " + response.code() + "\n\n" + errormessage,
                                            false));
                                }

                                adapter.notifyItemInserted(chatList.size() - 1);
                                recyclerChat.smoothScrollToPosition(chatList.size() - 1);
                            } catch (Exception e) {
                                error = e.getMessage();
                            }

                            chatList.add(new ChatMessage(
                                    "Error " + response.code() + "\n\n" + error,
                                    false));

                            adapter.notifyItemInserted(chatList.size() - 1);
                            recyclerChat.smoothScrollToPosition(chatList.size() - 1);
                        }
                    }

                    @Override
                    public void onFailure(
                            @NonNull Call<GeminiResponse> call,
                            @NonNull Throwable t) {

                        chatList.add(new ChatMessage(
                                "Network Error\n\n" + t.getMessage(),
                                false));

                        adapter.notifyItemInserted(chatList.size() - 1);
                        recyclerChat.smoothScrollToPosition(chatList.size() - 1);

                        Toast.makeText(
                                ChatActivity.this,
                                "Connection Failed",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                });
    }

    private void startVoiceRecognition() {

        // Check microphone permission
        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.RECORD_AUDIO)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.RECORD_AUDIO},
                    100);

            return;
        }

        // Create speech recognition intent
        Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);

        intent.putExtra(
                RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);

        intent.putExtra(
                RecognizerIntent.EXTRA_LANGUAGE,
                Locale.getDefault());

        intent.putExtra(
                RecognizerIntent.EXTRA_PROMPT,
                "Speak your farming question");

        intent.putExtra(
                RecognizerIntent.EXTRA_MAX_RESULTS,
                1);

        try {

            speechLauncher.launch(intent);

        } catch (Exception e) {

            Toast.makeText(
                    this,
                    "Speech Recognition is not available on this device.",
                    Toast.LENGTH_LONG
            ).show();

        }

    }

    private void checkCameraPermission() {

        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED) {

            cameraLauncher.launch(null);
            // Camera will be opened in Part 7

        } else {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.CAMERA},
                    CAMERA_PERMISSION_CODE
            );


        }

    }
    private DiseaseReport parseDiseaseReport(String json) {

        DiseaseReport report = new DiseaseReport();

        try {

            JSONObject object = new JSONObject(json);

            report.setCrop(object.optString("crop"));
            report.setDisease(object.optString("disease"));
            report.setSeverity(object.optString("severity"));
            report.setSymptoms(object.optString("symptoms"));
            report.setOrganicTreatment(object.optString("organicTreatment"));
            report.setChemicalTreatment(object.optString("chemicalTreatment"));
            report.setFertilizer(object.optString("fertilizer"));
            report.setPrevention(object.optString("prevention"));
            report.setRecovery(object.optString("recovery"));

        } catch (JSONException e) {

            e.printStackTrace();
        }

        return report;
    }
    private String bitmapToBase64(Bitmap bitmap) {

        ByteArrayOutputStream stream = new ByteArrayOutputStream();

        bitmap.compress(
                Bitmap.CompressFormat.JPEG,
                90,
                stream
        );

        byte[] imageBytes = stream.toByteArray();

        return Base64.encodeToString(
                imageBytes,
                Base64.NO_WRAP
        );
    }
    private void analyzeCropImage() {

        if (capturedImage == null) {

            Toast.makeText(
                    this,
                    "Please capture an image first.",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }


        String imageData = bitmapToBase64(capturedImage);

        VisionPart textPart = new VisionPart(
                "You are a strict agricultural vision assistant.\n\n" +

                        "FIRST decide whether the image clearly contains a real crop/plant leaf.\n" +
                        "If it is a person, animal, phone, vehicle, building, food, tool, landscape, random object, blank image, or no clear plant/leaf is visible, DO NOT invent a disease.\n" +
                        "For those cases set crop to Not a plant, disease to Not a plant image, severity to None, and explain that the user should photograph a clear crop leaf.\n" +
                        "If the image is blurry, too dark, too distant, or ambiguous, reject it rather than guessing.\n" +
                        "Only identify a disease when the plant/leaf is clearly visible and the evidence is sufficient.\n\n" +
                        "Analyze the crop image and respond ONLY in valid JSON.\n" +
                        "Do not use Markdown.\n" +
                        "Do not use headings.\n" +
                        "Do not add explanations outside JSON.\n\n" +

                        "Return exactly this format:\n\n" +

                        "{\n" +
                        "\"crop\":\"\",\n" +
                        "\"disease\":\"\",\n" +
                        "\"severity\":\"\",\n" +
                        "\"symptoms\":\"\",\n" +
                        "\"organicTreatment\":\"\",\n" +
                        "\"chemicalTreatment\":\"\",\n" +
                        "\"fertilizer\":\"\",\n" +
                        "\"prevention\":\"\",\n" +
                        "\"recovery\":\"\"\n" +
                        "}"
        );

        VisionPart imagePart =
                new VisionPart(
                        new InlineData(
                                "image/jpeg",
                                imageData
                        )
                );

        VisionContent content =
                new VisionContent(
                        java.util.Arrays.asList(
                                textPart,
                                imagePart
                        )
                );

        VisionRequest request =
                new VisionRequest(
                        java.util.Collections.singletonList(content)
                );

        GeminiService service =
                RetrofitGeminiClient.getClient();

        service.generateVisionContent(
                GeminiApi.API_KEY,
                request
        ).enqueue(new Callback<GeminiResponse>() {

            @Override
            public void onResponse(
                    @NonNull Call<GeminiResponse> call,
                    @NonNull Response<GeminiResponse> response) {

                if (response.isSuccessful()
                        && response.body() != null
                        && response.body().getCandidates() != null
                        && !response.body().getCandidates().isEmpty()) {

                    String answer =
                            response.body()
                                    .getCandidates()
                                    .get(0)
                                    .getContent()
                                    .getParts()
                                    .get(0)
                                    .getText();

                    DiseaseReport report = parseDiseaseReport(answer);

                    String formatted =
                            "🌱 Crop: " + report.getCrop() + "\n\n" +
                                    "🦠 Disease: " + report.getDisease() + "\n\n" +
                                    "⚠ Severity: " + report.getSeverity() + "\n\n" +
                                    "📋 Symptoms:\n" + report.getSymptoms() + "\n\n" +
                                    "🌿 Organic Treatment:\n" + report.getOrganicTreatment() + "\n\n" +
                                    "🧪 Chemical Treatment:\n" + report.getChemicalTreatment() + "\n\n" +
                                    "💊 Fertilizer:\n" + report.getFertilizer() + "\n\n" +
                                    "🛡 Prevention:\n" + report.getPrevention() + "\n\n" +
                                    "📅 Recovery:\n" + report.getRecovery();

                    chatList.add(new ChatMessage(formatted, false));
                    DiseaseHistory history = new DiseaseHistory();

                    history.crop = report.getCrop();
                    history.disease = report.getDisease();
                    history.report = formatted;
                    history.timestamp = System.currentTimeMillis();

                    historyRepository.insert(history);
                    adapter.notifyItemInserted(chatList.size() - 1);
                    recyclerChat.smoothScrollToPosition(chatList.size() - 1);

                } else {

                    String error = "Vision analysis failed.";

                    if (response.errorBody() != null) {
                        try {
                            error = response.errorBody().string();
                        } catch (Exception ignored) {
                        }
                    }

                    Toast.makeText(
                            ChatActivity.this,
                            error,
                            Toast.LENGTH_LONG
                    ).show();
                }
            }

            @Override
            public void onFailure(
                    @NonNull Call<GeminiResponse> call,
                    @NonNull Throwable t) {

                Toast.makeText(
                        ChatActivity.this,
                        "Network Error: " + t.getMessage(),
                        Toast.LENGTH_LONG
                ).show();

                t.printStackTrace();
            }
        });
    }

    @Override
    public void onInit(int status) {

        if (status == TextToSpeech.SUCCESS) {

            int result = textToSpeech.setLanguage(Locale.ENGLISH);

            if (result == TextToSpeech.LANG_MISSING_DATA
                    || result == TextToSpeech.LANG_NOT_SUPPORTED) {

                Toast.makeText(
                        this,
                        "English language is not supported on this device.",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                textToSpeech.setSpeechRate(0.95f);
                textToSpeech.setPitch(1.0f);

                Toast.makeText(
                        this,
                        "AI Voice Ready",
                        Toast.LENGTH_SHORT
                ).show();
            }

        } else {

            Toast.makeText(
                    this,
                    "Text-to-Speech initialization failed.",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    @Override
    protected void onDestroy() {

        if (textToSpeech != null) {
            textToSpeech.stop();
            textToSpeech.shutdown();
        }

        super.onDestroy();
    }
}