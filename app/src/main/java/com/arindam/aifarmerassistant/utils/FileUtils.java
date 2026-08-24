package com.arindam.aifarmerassistant.utils;

import android.content.Context;
import android.net.Uri;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class FileUtils {

    /**
     * Convert a content:// Uri from the gallery into
     * a temporary File stored inside cache directory.
     */
    public static File uriToFile(Context context, Uri uri) throws IOException {

        InputStream inputStream =
                context.getContentResolver().openInputStream(uri);

        File tempFile =
                File.createTempFile(
                        "profile_",
                        ".jpg",
                        context.getCacheDir());

        FileOutputStream outputStream =
                new FileOutputStream(tempFile);

        byte[] buffer = new byte[4096];

        int bytesRead;

        while ((bytesRead = inputStream.read(buffer)) != -1) {

            outputStream.write(buffer, 0, bytesRead);

        }

        outputStream.flush();

        outputStream.close();

        inputStream.close();

        return tempFile;
    }

}