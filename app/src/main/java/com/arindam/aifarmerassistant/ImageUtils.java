package com.arindam.aifarmerassistant;

import android.graphics.Bitmap;

import java.io.ByteArrayOutputStream;
import java.util.Base64;

public class ImageUtils {

    public static String bitmapToBase64(Bitmap bitmap) {

        ByteArrayOutputStream stream = new ByteArrayOutputStream();

        // 68% JPEG quality keeps leaf symptoms while reducing Gemini upload size.
        bitmap.compress(Bitmap.CompressFormat.JPEG, 68, stream);

        byte[] imageBytes = stream.toByteArray();

        return Base64.getEncoder().encodeToString(imageBytes);
    }

}