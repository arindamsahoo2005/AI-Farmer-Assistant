package com.arindam.aifarmerassistant;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;

import org.tensorflow.lite.Interpreter;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.List;

public class TensorFlowLiteHelper {

    private static final int INPUT_SIZE = 224;
    private static final int PIXEL_SIZE = 3;
    private static final int BYTES_PER_CHANNEL = 4;

    private Interpreter interpreter;
    private List<String> labels;

    public TensorFlowLiteHelper(Context context) throws IOException {

        Interpreter.Options options = new Interpreter.Options();
        options.setNumThreads(4);

        interpreter = new Interpreter(loadModelFile(context), options);

        labels = loadLabels(context);
    }

    private MappedByteBuffer loadModelFile(Context context) throws IOException {

        AssetFileDescriptor fileDescriptor =
                context.getAssets().openFd("model.tflite");

        FileInputStream inputStream =
                new FileInputStream(fileDescriptor.getFileDescriptor());

        FileChannel fileChannel = inputStream.getChannel();

        long startOffset = fileDescriptor.getStartOffset();
        long declaredLength = fileDescriptor.getDeclaredLength();

        return fileChannel.map(
                FileChannel.MapMode.READ_ONLY,
                startOffset,
                declaredLength
        );
    }

    private List<String> loadLabels(Context context) throws IOException {

        List<String> labelList = new ArrayList<>();

        BufferedReader reader =
                new BufferedReader(
                        new InputStreamReader(
                                context.getAssets().open("labels.txt")));

        String line;

        while ((line = reader.readLine()) != null) {
            labelList.add(line);
        }

        reader.close();

        return labelList;
    }

    public PredictionResult classify(Bitmap bitmap) {

        Bitmap resizedBitmap =
                Bitmap.createScaledBitmap(bitmap, INPUT_SIZE, INPUT_SIZE, true);

        ByteBuffer inputBuffer =
                ByteBuffer.allocateDirect(
                        INPUT_SIZE * INPUT_SIZE * PIXEL_SIZE * BYTES_PER_CHANNEL);

        inputBuffer.order(ByteOrder.nativeOrder());

        int[] pixels = new int[INPUT_SIZE * INPUT_SIZE];

        resizedBitmap.getPixels(
                pixels,
                0,
                INPUT_SIZE,
                0,
                0,
                INPUT_SIZE,
                INPUT_SIZE
        );

        int pixel = 0;

        for (int i = 0; i < INPUT_SIZE; i++) {

            for (int j = 0; j < INPUT_SIZE; j++) {

                int value = pixels[pixel++];

                inputBuffer.putFloat(((value >> 16) & 0xFF) / 255.0f);
                inputBuffer.putFloat(((value >> 8) & 0xFF) / 255.0f);
                inputBuffer.putFloat((value & 0xFF) / 255.0f);
            }
        }

        float[][] output = new float[1][labels.size()];

        interpreter.run(inputBuffer, output);

        int bestIndex = 0;

        float bestScore = output[0][0];

        for (int i = 1; i < output[0].length; i++) {

            if (output[0][i] > bestScore) {

                bestScore = output[0][i];
                bestIndex = i;
            }
        }

        return new PredictionResult(
                labels.get(bestIndex),
                bestScore
        );
    }

    public void close() {

        if (interpreter != null) {
            interpreter.close();
        }
    }
}