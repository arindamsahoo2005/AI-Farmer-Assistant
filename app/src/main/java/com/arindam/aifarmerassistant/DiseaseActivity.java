package com.arindam.aifarmerassistant;

import android.Manifest;
import android.app.AlertDialog;
import android.content.ContentValues;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import com.arindam.aifarmerassistant.database.DiseaseHistory;
import com.arindam.aifarmerassistant.database.HistoryRepository;
import android.content.Intent;

public class DiseaseActivity extends BaseActivity {
    private HistoryRepository historyRepository;
    private Button btnHistory;


    private static final int CAMERA_PERMISSION_REQUEST = 101;

    private ImageView imgLeaf;

    private Button btnCamera;
    private Button btnGallery;
    private Button btnAnalyze;

    private TextView txtDisease;
    private TextView txtConfidence;
    private TextView txtTreatment;
    private TextView txtPrevention;
    private TextView txtStatus;

    private ProgressBar progressConfidence;

    private Uri selectedImageUri;




    private TensorFlowLiteHelper tfHelper;
    private GeminiService geminiService;
    private PlantImageValidator plantImageValidator;
    private GeminiVisionManager geminiVisionManager;

    private AlertDialog loadingDialog;

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    // ====================================
    // Camera Launcher
    // ====================================

    private final ActivityResultLauncher<Uri> takePicture =
            registerForActivityResult(
                    new ActivityResultContracts.TakePicture(),
                    success -> {

                        if (success && selectedImageUri != null) {

                            imgLeaf.setImageURI(selectedImageUri);

                            Toast.makeText(
                                    this,
                                    getString(R.string.image_captured_successfully),
                                    Toast.LENGTH_SHORT
                            ).show();

                        }

                    });

    // ====================================
    // Gallery Launcher
    // ====================================

    private final ActivityResultLauncher<PickVisualMediaRequest> pickMedia =
            registerForActivityResult(
                    new ActivityResultContracts.PickVisualMedia(),
                    uri -> {

                        if (uri != null) {

                            selectedImageUri = uri;
                            imgLeaf.setImageURI(uri);

                        } else {

                            Toast.makeText(
                                    this,
                                    getString(R.string.no_image_selected),
                                    Toast.LENGTH_SHORT
                            ).show();

                        }

                    });
    // ====================================
    // onCreate()
    // ====================================

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_disease);
        historyRepository = new HistoryRepository(this);

        // ==============================
        // Camera Permission
        // ==============================

        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.CAMERA},
                    CAMERA_PERMISSION_REQUEST
            );

        }

        // ==============================
        // Initialize Views
        // ==============================

        imgLeaf = findViewById(R.id.imgLeaf);

        btnCamera = findViewById(R.id.btnCamera);
        btnGallery = findViewById(R.id.btnGallery);
        btnAnalyze = findViewById(R.id.btnAnalyze);
        btnHistory = findViewById(R.id.btnHistory);

        txtDisease = findViewById(R.id.txtDisease);
        txtConfidence = findViewById(R.id.txtConfidence);
        txtTreatment = findViewById(R.id.txtTreatment);
        txtPrevention = findViewById(R.id.txtPrevention);
        txtStatus = findViewById(R.id.txtStatus);

        progressConfidence =
                findViewById(R.id.progressConfidence);

        // ==============================
        // Fade Animation
        // ==============================

        Animation fade =
                AnimationUtils.loadAnimation(
                        this,
                        R.anim.fade_in
                );

        txtDisease.startAnimation(fade);
        txtConfidence.startAnimation(fade);
        txtTreatment.startAnimation(fade);
        txtPrevention.startAnimation(fade);
        txtStatus.startAnimation(fade);

        // ==============================
        // Loading Dialog
        // ==============================

        AlertDialog.Builder builder =
                new AlertDialog.Builder(this);

        builder.setView(
                LayoutInflater.from(this)
                        .inflate(
                                R.layout.dialog_loading,
                                null
                        )
        );

        builder.setCancelable(false);

        loadingDialog = builder.create();

        // ==============================
        // Load TensorFlow Lite Model
        // ==============================

        try {

            tfHelper =
                    new TensorFlowLiteHelper(this);
            geminiService = RetrofitGeminiClient.getClient();
            plantImageValidator = new PlantImageValidator();
            geminiVisionManager = new GeminiVisionManager(this);

        } catch (IOException e) {

            e.printStackTrace();

            Toast.makeText(
                    this,
                    getString(R.string.failed_to_load_ai_model),
                    Toast.LENGTH_LONG
            ).show();

        }
        // ====================================
        // Camera Button
        // ====================================

        btnCamera.setOnClickListener(v -> {

            ContentValues values = new ContentValues();

            values.put(
                    MediaStore.Images.Media.TITLE,
                    getString(R.string.leaf_image)
            );

            selectedImageUri = getContentResolver().insert(
                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                    values
            );

            if (selectedImageUri != null) {

                takePicture.launch(selectedImageUri);

            } else {

                Toast.makeText(
                        this,
                        getString(R.string.unable_to_open_camera),
                        Toast.LENGTH_SHORT
                ).show();

            }

        });

        // ====================================
        // Gallery Button
        // ====================================

        btnGallery.setOnClickListener(v ->

                pickMedia.launch(

                        new PickVisualMediaRequest.Builder()

                                .setMediaType(
                                        ActivityResultContracts
                                                .PickVisualMedia
                                                .ImageOnly.INSTANCE
                                )

                                .build()

                )

        );

        // ====================================
        // Analyze Button
        // ====================================

        btnAnalyze.setOnClickListener(v -> {

            if (selectedImageUri == null) {

                Toast.makeText(
                        this,
                        getString(R.string.select_image_first),
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            if (tfHelper == null) {

                Toast.makeText(
                        this,
                        getString(R.string.ai_model_not_loaded),
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            loadingDialog.show();

            executor.execute(() -> {

                try {

                    Bitmap bitmap;

                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {

                        ImageDecoder.Source source =
                                ImageDecoder.createSource(
                                        getContentResolver(),
                                        selectedImageUri
                                );

                        bitmap = ImageDecoder.decodeBitmap(source);

                    } else {

                        bitmap = MediaStore.Images.Media.getBitmap(
                                getContentResolver(),
                                selectedImageUri
                        );

                    }

                    bitmap = bitmap.copy(
                            Bitmap.Config.ARGB_8888,
                            true
                    );

                    // Bitmap is reassigned above, so it is not "effectively final".
                    // Keep a final reference for the asynchronous validation callback.
                    final Bitmap analysisBitmap = bitmap;

                    // Run ONE visual diagnosis request. The previous implementation made
                    // a separate Gemini plant-validation request first and then a second
                    // Gemini disease request. That doubled network latency. The main disease
                    // prompt already verifies that a real plant is present, so send the image
                    // directly to the diagnosis call. If Gemini is unavailable, the existing
                    // local TFLite classifier still uses the vegetation safety gate.
                    runGeminiDiagnosis(analysisBitmap, "UNKNOWN");

                } catch (Exception e) {

                    runOnUiThread(() -> {

                        if (loadingDialog != null &&
                                loadingDialog.isShowing()) {

                            loadingDialog.dismiss();

                        }

                        Toast.makeText(
                                DiseaseActivity.this,
                                getString(R.string.prediction_failed)
                                        + "\n"
                                        + e.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();

                    });

                }

            });

        });
        btnHistory.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DiseaseActivity.this,
                    HistoryActivity.class
            );

            startActivity(intent);

        });

    } // End onCreate()
    private void runGeminiDiagnosis(Bitmap bitmap, String cropHint) {
        if (geminiVisionManager == null || BuildConfig.GEMINI_API_KEY == null
                || BuildConfig.GEMINI_API_KEY.trim().isEmpty()) {
            executor.execute(() -> classifyVerifiedPlant(bitmap, cropHint));
            return;
        }

        geminiVisionManager.detectCropDisease(bitmap, new GeminiVisionManager.GeminiCallback() {
            @Override
            public void onSuccess(String result) {
                String plant = extractField(result, "Plant:");
                if (plant != null && plant.trim().equalsIgnoreCase("No")) {
                    finishInvalidImage("⚠️ No crop/plant was detected in this image.");
                    return;
                }

                String disease = extractField(result, "Disease:");
                String crop = extractField(result, "Crop:");
                String confidenceText = extractField(result, "Confidence:");

                if (disease == null || disease.trim().isEmpty()
                        || disease.equalsIgnoreCase("Uncertain")) {
                    executor.execute(() -> classifyVerifiedPlant(bitmap, cropHint));
                    return;
                }
                if (disease.equalsIgnoreCase("Not a plant image")
                        || disease.toLowerCase(Locale.US).contains("no plant")) {
                    finishInvalidImage("⚠️ No clear crop/plant detected. Please upload a crop or affected leaf image.");
                    return;
                }

                showGeminiDiagnosis(result, crop, disease, confidenceText);
            }

            @Override
            public void onError(String error) {
                // Keep the local TFLite model as a fallback when Gemini is unavailable.
                executor.execute(() -> classifyVerifiedPlant(bitmap, cropHint));
            }
        });
    }

    private String extractField(String report, String field) {
        if (report == null || field == null) return null;

        // Gemini normally follows the requested plain-text format, but it may
        // occasionally add Markdown markers such as **Plant:** or ```text.
        // Normalize those markers before extracting the value so a valid plant
        // diagnosis is not unnecessarily sent to the weaker local fallback.
        String normalized = report
                .replace("**", "")
                .replace("__", "")
                .replace("`", "")
                .replace("#", "");

        String upper = normalized.toUpperCase(Locale.US);
        String target = field.toUpperCase(Locale.US);
        int start = upper.indexOf(target);
        if (start < 0) return null;
        start += field.length();
        int end = normalized.indexOf('\n', start);
        String value = end >= 0 ? normalized.substring(start, end) : normalized.substring(start);
        return value.trim().replace("*", "");
    }

    private void showGeminiDiagnosis(String report, String crop, String disease, String confidenceText) {
        final String finalCrop = (crop == null || crop.trim().isEmpty()) ? "Unknown" : crop.trim();
        final String finalDisease = (disease == null || disease.trim().isEmpty()) ? "Unknown" : disease.trim();
        final String finalReport = (report == null || report.trim().isEmpty())
                ? "AI analysis completed, but no detailed report was returned."
                : report.trim();
        final int confidence = parseConfidence(confidenceText);
        final boolean healthy = finalDisease.toLowerCase(Locale.US).contains("healthy");

        // Save the report BEFORE publishing the completed result to the UI.
        // This removes the old race where the user could open Previous Reports
        // while Room was still processing the asynchronous insert.
        executor.execute(() -> {
            try {
                DiseaseHistory history = new DiseaseHistory();
                history.crop = finalCrop;
                history.disease = finalDisease;
                history.report = finalReport;
                history.timestamp = System.currentTimeMillis();
                historyRepository.insertBlocking(history);
            } catch (Exception e) {
                android.util.Log.e("DiseaseHistory", "Could not save AI report", e);
            }

            runOnUiThread(() -> {
                if (loadingDialog != null && loadingDialog.isShowing()) loadingDialog.dismiss();

                txtDisease.setText(getString(R.string.disease_label) + finalDisease
                        + (finalCrop.isEmpty() || "Unknown".equalsIgnoreCase(finalCrop)
                        ? "" : "\nCrop: " + finalCrop));
                txtConfidence.setText("AI Confidence: " + (confidence >= 0 ? confidence + "%" : "AI visual analysis"));
                progressConfidence.setProgress(confidence >= 0 ? confidence : 0);

                if (healthy) {
                    txtStatus.setText(getString(R.string.healthy_plant));
                    txtStatus.setBackgroundColor(getResources().getColor(android.R.color.holo_green_dark));
                } else {
                    txtStatus.setText(getString(R.string.disease_detected));
                    txtStatus.setBackgroundColor(getResources().getColor(android.R.color.holo_red_dark));
                }

                txtTreatment.setText(finalReport);
                String prevention = extractSection(finalReport, "Prevention:");
                txtPrevention.setText(prevention == null || prevention.isEmpty()
                        ? "Follow the prevention guidance shown in the AI report."
                        : prevention);

                Animation slide = AnimationUtils.loadAnimation(DiseaseActivity.this, R.anim.slide_up);
                txtDisease.startAnimation(slide);
                txtConfidence.startAnimation(slide);
                txtTreatment.startAnimation(slide);
                txtPrevention.startAnimation(slide);
                txtStatus.startAnimation(slide);

                Toast.makeText(DiseaseActivity.this, "AI visual diagnosis completed", Toast.LENGTH_SHORT).show();
            });
        });
    }

    private int parseConfidence(String value) {
        if (value == null) return -1;
        String digits = value.replaceAll("[^0-9]", "");
        if (digits.isEmpty()) return -1;
        try {
            int n = Integer.parseInt(digits);
            return Math.max(0, Math.min(100, n));
        } catch (Exception e) {
            return -1;
        }
    }

    private String extractSection(String report, String heading) {
        if (report == null) return "";
        String upper = report.toUpperCase(Locale.US);
        String h = heading.toUpperCase(Locale.US);
        int start = upper.indexOf(h);
        if (start < 0) return "";
        start += heading.length();
        String[] next = {"SEVERITY:", "ORGANIC TREATMENT:", "CHEMICAL TREATMENT:", "SYMPTOMS:", "CAUSE:"};
        int end = report.length();
        for (String n : next) {
            int p = upper.indexOf(n, start);
            if (p >= 0 && p < end) end = p;
        }
        return report.substring(start, end).trim();
    }

    private void finishInvalidImage(String message) {
        runOnUiThread(() -> {
            if (loadingDialog != null && loadingDialog.isShowing()) loadingDialog.dismiss();
            txtDisease.setText("No confident plant disease detected");
            txtConfidence.setText("Confidence: --");
            txtStatus.setText(message);
            txtStatus.setBackgroundColor(getResources().getColor(android.R.color.darker_gray));
            txtTreatment.setText("The image was rejected because the app could not verify a clear crop/plant subject.\n\nTake a close photo of one affected leaf, keep it in focus, and avoid people or objects in the frame.");
            txtPrevention.setText("Tip: fill most of the frame with the leaf. Use daylight and avoid glare, heavy blur, or distant shots.");
            progressConfidence.setProgress(0);
        });
    }

    private void classifyVerifiedPlant(Bitmap bitmap, String cropHint) {
        try {
            // Local fallback must still reject obvious non-plant photos. This is only a
            // lightweight safety check; Gemini remains the primary visual verifier.
            if (!looksLikeVegetation(bitmap)) {
                finishInvalidImage("⚠️ No clear crop/plant detected. Please upload a crop or affected leaf image.");
                return;
            }

            PredictionResult result = tfHelper.classify(bitmap);

            // Genuine crop photos can score below the old 72% threshold because PlantVillage
            // is a closed-set model. After the visual/vegetation gate, 50% is enough to use
            // the local model without forcing it to reject real leaves.
            if (result.getConfidence() < 0.50f) {
                finishLowConfidence(result);
                return;
            }

            String diseaseKey = result.getDiseaseName()
                    .replace("Pepper,_bell", "Pepper__bell")
                    .trim();
            String crop = diseaseKey.split("___")[0];
            crop = crop.replace("(maize)", "Maize");
            crop = crop.replace("_", " ");

            DiseaseInfo diseaseInfo = DiseaseDatabase.getDisease(diseaseKey);
            if (diseaseInfo == null) {
                finishLowConfidence(result);
                return;
            }

            int confidence = (int) (result.getConfidence() * 100);
            final String finalCrop = crop == null || crop.trim().isEmpty() ? "Unknown" : crop.trim();
            final String finalDisease = diseaseInfo.getDiseaseName();
            final String localReport = getString(R.string.treatment_label) + "\n\n"
                    + diseaseInfo.getTreatment() + "\n\n"
                    + getString(R.string.prevention_label) + "\n\n"
                    + diseaseInfo.getPrevention();

            // classifyVerifiedPlant already runs on the background executor, so Room can
            // safely commit the report synchronously before the result becomes visible.
            DiseaseHistory history = new DiseaseHistory();
            history.crop = finalCrop;
            history.disease = finalDisease;
            history.report = localReport;
            history.timestamp = System.currentTimeMillis();
            historyRepository.insertBlocking(history);

            runOnUiThread(() -> {
                if (loadingDialog != null && loadingDialog.isShowing()) loadingDialog.dismiss();

                txtDisease.setText(getString(R.string.disease_label) + finalDisease);
                txtConfidence.setText(getString(R.string.confidence_label) + confidence + "%");
                progressConfidence.setProgress(confidence);

                if (diseaseKey.toLowerCase(Locale.US).contains("healthy")) {
                    txtStatus.setText(getString(R.string.healthy_plant));
                    txtStatus.setBackgroundColor(getResources().getColor(android.R.color.holo_green_dark));
                } else {
                    txtStatus.setText(getString(R.string.disease_detected));
                    txtStatus.setBackgroundColor(getResources().getColor(android.R.color.holo_red_dark));
                }

                txtTreatment.setText(getString(R.string.treatment_label) + "\n\n" + diseaseInfo.getTreatment());
                txtPrevention.setText(getString(R.string.prevention_label) + "\n\n" + diseaseInfo.getPrevention());

                Animation slide = AnimationUtils.loadAnimation(DiseaseActivity.this, R.anim.slide_up);
                txtDisease.startAnimation(slide);
                txtConfidence.startAnimation(slide);
                txtTreatment.startAnimation(slide);
                txtPrevention.startAnimation(slide);
                txtStatus.startAnimation(slide);

                Toast.makeText(DiseaseActivity.this, "Disease report saved", Toast.LENGTH_SHORT).show();
            });
        } catch (Exception e) {
            runOnUiThread(() -> {
                if (loadingDialog != null && loadingDialog.isShowing()) loadingDialog.dismiss();
                Toast.makeText(DiseaseActivity.this, getString(R.string.prediction_failed) + "\n" + e.getMessage(), Toast.LENGTH_LONG).show();
            });
        }
    }

    /**
     * Conservative local plant gate used only when Gemini vision is unavailable.
     *
     * IMPORTANT: the PlantVillage/TFLite model is a closed-set classifier. It will
     * always choose one of its disease classes for an arbitrary image. The old
     * gate counted brown/skin/wood/furniture pixels as "vegetation", which is why
     * chairs, rooms, people and religious artwork could reach the disease model.
     *
     * We now count only green/yellow-green vegetation hues and require a meaningful
     * amount of vegetation in the image or its central region. This intentionally
     * favors rejecting a doubtful object over inventing a disease.
     */
    private boolean looksLikeVegetation(Bitmap source) {
        if (source == null) return false;

        Bitmap small = Bitmap.createScaledBitmap(source, 96, 96, true);
        int w = small.getWidth();
        int h = small.getHeight();
        int vegetationPixels = 0;
        int centerVegetationPixels = 0;
        int total = w * h;
        int centerTotal = 0;
        float[] hsv = new float[3];

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                int c = small.getPixel(x, y);
                Color.colorToHSV(c, hsv);

                float hue = hsv[0];
                float saturation = hsv[1];
                float value = hsv[2];

                // Typical leaf/crop green plus yellow-green damaged foliage.
                boolean greenLeaf = hue >= 32f && hue <= 100f
                        && saturation >= 0.28f
                        && value >= 0.16f;
                boolean yellowGreenLeaf = hue >= 22f && hue < 45f
                        && saturation >= 0.38f
                        && value >= 0.22f;

                boolean vegetation = greenLeaf || yellowGreenLeaf;

                if (vegetation) {
                    vegetationPixels++;
                }

                if (x >= w * 0.15f && x < w * 0.85f
                        && y >= h * 0.15f && y < h * 0.85f) {
                    centerTotal++;
                    if (vegetation) {
                        centerVegetationPixels++;
                    }
                }
            }
        }

        float overallRatio = total == 0
                ? 0f
                : (float) vegetationPixels / total;
        float centerRatio = centerTotal == 0
                ? 0f
                : (float) centerVegetationPixels / centerTotal;

        // These values are deliberately conservative. They reject the object/room,
        // person and artwork examples while still accepting a crop filling the frame.
        return overallRatio >= 0.12f || centerRatio >= 0.20f;
    }

    private void finishLowConfidence(PredictionResult result) {
        int confidence = (int) (result.getConfidence() * 100);
        runOnUiThread(() -> {
            if (loadingDialog != null && loadingDialog.isShowing()) loadingDialog.dismiss();
            txtDisease.setText("No confident plant disease detected");
            txtConfidence.setText("Confidence: " + confidence + "%");
            txtStatus.setText("⚠️ The plant is visible, but the disease result is uncertain.");
            txtTreatment.setText("Take a closer, well-lit photo of the affected leaf and try again.");
            txtPrevention.setText("Keep the leaf centered, in focus, and free from distracting objects.");
            progressConfidence.setProgress(confidence);
        });
    }

    private void saveHistory(String crop, String disease, String report) {
        DiseaseHistory history = new DiseaseHistory();
        history.crop = crop == null || crop.trim().isEmpty() ? "Unknown" : crop.trim();
        history.disease = disease == null || disease.trim().isEmpty() ? "Unknown" : disease.trim();
        history.report = report == null ? "" : report;
        history.timestamp = System.currentTimeMillis();
        historyRepository.insert(history);
    }
    // ====================================
    private String getCurrentLanguage() {

        String language = Locale.getDefault().getLanguage();

        switch (language) {

            case "hi":
                return "Hindi";

            case "bn":
                return "Bengali";

            default:
                return "English";
        }
    }
    private String getCropName(String diseaseName) {

        if (diseaseName == null) return "Unknown";

        diseaseName = diseaseName.toLowerCase();

        if (diseaseName.contains("apple")) return "Apple";
        if (diseaseName.contains("blueberry")) return "Blueberry";
        if (diseaseName.contains("cherry")) return "Cherry";
        if (diseaseName.contains("corn")) return "Corn";
        if (diseaseName.contains("maize")) return "Corn";
        if (diseaseName.contains("grape")) return "Grape";
        if (diseaseName.contains("orange")) return "Orange";
        if (diseaseName.contains("peach")) return "Peach";
        if (diseaseName.contains("pepper")) return "Bell Pepper";
        if (diseaseName.contains("potato")) return "Potato";
        if (diseaseName.contains("raspberry")) return "Raspberry";
        if (diseaseName.contains("soybean")) return "Soybean";
        if (diseaseName.contains("squash")) return "Squash";
        if (diseaseName.contains("strawberry")) return "Strawberry";
        if (diseaseName.contains("tomato")) return "Tomato";

        return "Unknown";
    }
    private String buildGeminiPrompt(DiseaseInfo info) {

        String language = getCurrentLanguage();

        return "You are a senior agricultural scientist.\n\n"

                + "Reply ONLY in " + language + ".\n\n"

                + "Do NOT use Markdown.\n"
                + "Do NOT use **, ##, ###, ---, tables or HTML.\n"
                + "Do NOT make text bold.\n"
                + "Do NOT write long explanations.\n"
                + "Use simple language for farmers.\n\n"

                + "Crop: " + info.getDiseaseName() + "\n"
                + "Disease: " + info.getDiseaseName() + "\n\n"

                + "Known Treatment:\n"
                + info.getTreatment() + "\n\n"

                + "Known Prevention:\n"
                + info.getPrevention() + "\n\n"

                + "Return ONLY in this format:\n\n"

                + "Symptoms:\n"
                + "- point\n"
                + "- point\n\n"

                + "Severity:\n"
                + "Low / Moderate / High\n\n"

                + "Organic Treatment:\n"
                + "- point\n"
                + "- point\n\n"

                + "Chemical Treatment:\n"
                + "- point\n"
                + "- point\n\n"

                + "Prevention:\n"
                + "- point\n"
                + "- point\n"
                + "- point\n\n"

                + "Recovery Time:\n"
                + "One short line\n\n"

                + "Farmer Advice:\n"
                + "Two short sentences only.";
    }
    private String formatGeminiReport(String report) {

        if (report == null) return "";

        return report
                .replace("Disease Name", "🌱 Disease Name")
                .replace("Symptoms", "⚠ Symptoms")
                .replace("Severity", "📊 Severity")
                .replace("Organic Treatment", "🌿 Organic Treatment")
                .replace("Chemical Treatment", "🧪 Chemical Treatment")
                .replace("Fertilizer Recommendation", "🌾 Fertilizer Recommendation")
                .replace("Prevention Tips", "🛡 Prevention Tips")
                .replace("Recovery Time", "⏳ Recovery Time")
                .replace("Additional Advice", "💡 Additional Advice");
    }
    // onDestroy()
    // ====================================

    @Override
    protected void onDestroy() {

        super.onDestroy();

        if (tfHelper != null) {
            tfHelper.close();
        }

        executor.shutdown();
    }
}