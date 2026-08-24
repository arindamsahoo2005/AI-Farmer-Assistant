package com.arindam.aifarmerassistant;

import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.pdf.PdfDocument;
import android.net.Uri;
import android.os.Environment;
import android.widget.Toast;

import androidx.core.content.FileProvider;

import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import android.graphics.Color;

public class PdfUtils {

    private static final int PAGE_WIDTH = 595;
    private static final int PAGE_HEIGHT = 842;

    private static final int LEFT = 40;
    private static final int RIGHT = 555;
    private static final int TOP = 40;
    private static final int BOTTOM = 800;

    private static PdfDocument pdfDocument;
    private static PdfDocument.Page page;
    private static Canvas canvas;

    private static Paint titlePaint;
    private static Paint subTitlePaint;
    private static Paint headingPaint;
    private static Paint textPaint;
    private static Paint linePaint;

    private static int pageNumber;
    private static int y;

    public static File createPdf(
            Context context,
            String crop,
            String disease,
            String report

    ) {

        pdfDocument = new PdfDocument();

        pageNumber = 1;

        startNewPage();

        initializePaints();

        drawHeader();
        drawSeverity(disease);
        Paint watermark=new Paint();

        watermark.setColor(Color.LTGRAY);

        watermark.setTextSize(45);

        watermark.setAlpha(25);

        canvas.save();

        canvas.rotate(-30);

        canvas.drawText(
                "AI FARMER ASSISTANT",
                60,
                420,
                watermark
        );

        canvas.restore();

        drawReportInfo(crop, disease);
        drawSectionTitle("📄 AI Disease Report");
        drawWrappedText(report);


        drawFooter();

        finishCurrentPage();

        File folder =
                Environment.getExternalStoragePublicDirectory(
                        Environment.DIRECTORY_DOWNLOADS
                );

        if (!folder.exists()) {
            folder.mkdirs();
        }

        File file = new File(
                folder,
                "Disease_Report_" +
                        System.currentTimeMillis() +
                        ".pdf"
        );

        try {

            pdfDocument.writeTo(
                    new FileOutputStream(file)
            );

            Toast.makeText(
                    context,
                    "Professional PDF Generated",
                    Toast.LENGTH_SHORT
            ).show();

        } catch (Exception e) {

            Toast.makeText(
                    context,
                    "PDF Generation Failed",
                    Toast.LENGTH_SHORT
            ).show();

            e.printStackTrace();
        }

        pdfDocument.close();

        return file;
    }

    private static void initializePaints() {

        titlePaint = new Paint();
        titlePaint.setTextSize(24);
        titlePaint.setFakeBoldText(true);

        subTitlePaint = new Paint();
        subTitlePaint.setTextSize(15);
        subTitlePaint.setFakeBoldText(true);

        headingPaint = new Paint();
        headingPaint.setTextSize(18);
        headingPaint.setFakeBoldText(true);

        textPaint = new Paint();
        textPaint.setTextSize(13);

        linePaint = new Paint();
        linePaint.setStrokeWidth(2);
    }

    private static void startNewPage() {

        PdfDocument.PageInfo pageInfo =
                new PdfDocument.PageInfo.Builder(
                        PAGE_WIDTH,
                        PAGE_HEIGHT,
                        pageNumber
                ).create();

        page = pdfDocument.startPage(pageInfo);

        canvas = page.getCanvas();

        y = TOP;
    }

    private static void finishCurrentPage() {

        pdfDocument.finishPage(page);
    }

    private static void drawHeader() {

        Paint green = new Paint();
        green.setColor(Color.parseColor("#2E7D32"));

        canvas.drawRect(
                0,
                0,
                PAGE_WIDTH,
                85,
                green
        );

        titlePaint.setColor(Color.WHITE);

        canvas.drawText(
                "AI FARMER ASSISTANT",
                LEFT,
                40,
                titlePaint
        );

        subTitlePaint.setColor(Color.WHITE);



        y = 105;

        y += 30;

        canvas.drawText(
                "Smart Crop Disease Diagnostic Report",
                LEFT,
                y,
                subTitlePaint
        );

        y += 20;

        canvas.drawLine(
                LEFT,
                y,
                RIGHT,
                y,
                linePaint
        );

        y += 30;
    }
    private static void drawSeverity(String disease){

        Paint p=new Paint();

        if(disease.toLowerCase().contains("healthy"))
            p.setColor(Color.parseColor("#4CAF50"));
        else
            p.setColor(Color.parseColor("#E53935"));

        canvas.drawRoundRect(
                RIGHT-140,
                110,
                RIGHT,
                140,
                10,
                10,
                p
        );

        Paint t=new Paint();
        t.setColor(Color.WHITE);
        t.setFakeBoldText(true);
        t.setTextSize(14);

        String txt=disease.toLowerCase().contains("healthy")
                ?"HEALTHY":"DISEASE";

        canvas.drawText(
                txt,
                RIGHT-120,
                130,
                t
        );
    }
    private static void drawReportInfo(
            String crop,
            String disease
    ) {

        Paint boxPaint = new Paint();
        boxPaint.setColor(Color.rgb(245, 247, 250));

        Paint borderPaint = new Paint();
        borderPaint.setColor(Color.parseColor("#D0D7DE"));
        borderPaint.setStyle(Paint.Style.STROKE);
        borderPaint.setStrokeWidth(2);

        canvas.drawRoundRect(
                LEFT,
                y,
                RIGHT,
                y + 125,
                12,
                12,
                boxPaint
        );

        canvas.drawRoundRect(
                LEFT,
                y,
                RIGHT,
                y + 125,
                12,
                12,
                borderPaint
        );

        String date = new SimpleDateFormat(
                "dd MMM yyyy",
                Locale.getDefault()
        ).format(new Date());

        String time = new SimpleDateFormat(
                "hh:mm a",
                Locale.getDefault()
        ).format(new Date());

        Paint labelPaint = new Paint();
        labelPaint.setFakeBoldText(true);
        labelPaint.setTextSize(14);

        Paint valuePaint = new Paint();
        valuePaint.setTextSize(14);

        int yy = y + 25;

        canvas.drawText("Crop :", LEFT + 15, yy, labelPaint);
        canvas.drawText(crop, LEFT + 120, yy, valuePaint);

        yy += 22;

        canvas.drawText("Disease :", LEFT + 15, yy, labelPaint);
        canvas.drawText(disease, LEFT + 120, yy, valuePaint);

        yy += 22;

        canvas.drawText("Date :", LEFT + 15, yy, labelPaint);
        canvas.drawText(date, LEFT + 120, yy, valuePaint);

        yy += 22;

        canvas.drawText("Time :", LEFT + 15, yy, labelPaint);
        canvas.drawText(time, LEFT + 120, yy, valuePaint);

        yy += 22;

        canvas.drawText("Report ID :", LEFT + 15, yy, labelPaint);
        canvas.drawText(
                String.valueOf(System.currentTimeMillis()),
                LEFT + 120,
                yy,
                valuePaint
        );

        y += 145;
    }
    private static void drawSectionTitle(String title) {

        checkNewPage(40);

        canvas.drawText(
                title,
                LEFT,
                y,
                headingPaint
        );

        y += 12;

        canvas.drawLine(
                LEFT,
                y,
                RIGHT,
                y,
                linePaint
        );

        y += 22;
    }

    private static void drawWrappedText(String report) {

        if (report == null || report.trim().isEmpty()) {

            canvas.drawText(
                    "No AI Report Available.",
                    LEFT,
                    y,
                    textPaint
            );

            y += 25;
            return;
        }

        String[] lines = report.split("\n");

        Paint headingBg = new Paint();
        headingBg.setColor(Color.rgb(46, 125, 50));

        Paint headingText = new Paint();
        headingText.setColor(Color.WHITE);
        headingText.setFakeBoldText(true);
        headingText.setTextSize(15);

        Paint bodyText = new Paint();
        bodyText.setColor(Color.BLACK);
        bodyText.setTextSize(13);

        for (String line : lines) {

            line = line.trim();

            if (line.isEmpty()) {
                y += 10;
                continue;
            }

            if (line.startsWith("🌱") ||
                    line.startsWith("⚠") ||
                    line.startsWith("📊") ||
                    line.startsWith("🌿") ||
                    line.startsWith("🧪") ||
                    line.startsWith("🌾") ||
                    line.startsWith("🛡") ||
                    line.startsWith("⏳") ||
                    line.startsWith("💡")) {

                checkNewPage(45);

                canvas.drawRoundRect(
                        LEFT,
                        y,
                        RIGHT,
                        y + 28,
                        8,
                        8,
                        headingBg
                );

                canvas.drawText(
                        line,
                        LEFT + 10,
                        y + 19,
                        headingText
                );

                y += 38;

            } else {

                drawParagraph(line);
            }
        }
    }
    private static void drawParagraph(String text) {

        Paint body = new Paint();
        body.setColor(Color.DKGRAY);
        body.setTextSize(13);

        int start = 0;

        while (start < text.length()) {

            checkNewPage(22);

            int count = body.breakText(
                    text,
                    start,
                    text.length(),
                    true,
                    RIGHT - LEFT - 10,
                    null
            );

            canvas.drawText(
                    text,
                    start,
                    start + count,
                    LEFT + 8,
                    y,
                    body
            );

            start += count;
            y += 20;
        }

        y += 12;
    }

    private static void checkNewPage(int requiredHeight) {

        if (y + requiredHeight < BOTTOM) {
            return;
        }
        y+=30;

        canvas.drawLine(
                RIGHT-180,
                y,
                RIGHT,
                y,
                linePaint
        );

        y+=20;

        canvas.drawText(
                "AI Generated Report",
                RIGHT-160,
                y,
                textPaint
        );
        drawFooter();

        finishCurrentPage();

        pageNumber++;

        startNewPage();

        drawHeader();

    }

    private static void drawFooter() {

        canvas.drawLine(
                LEFT,
                BOTTOM,
                RIGHT,
                BOTTOM,
                linePaint
        );

        canvas.drawText(
                "Generated using AI Farmer Assistant\n" +
                        "AI Powered Crop Disease Diagnostic System\n" +
                        "\n" +
                        "© 2026 AI Farmer Assistant",
                LEFT,
                BOTTOM + 18,
                textPaint
        );

        canvas.drawText(
                "Page " + pageNumber,
                RIGHT - 60,
                BOTTOM + 18,
                textPaint
        );
    }

    // Share PDF
    // ======================================================
// Share PDF
// ======================================================

    public static void sharePdf(Context context, File file) {

        try {

            Uri uri = FileProvider.getUriForFile(
                    context,
                    context.getPackageName() + ".provider",
                    file
            );

            Intent intent = new Intent(Intent.ACTION_SEND);

            intent.setType("application/pdf");

            intent.putExtra(Intent.EXTRA_STREAM, uri);

            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

            intent.putExtra(
                    Intent.EXTRA_SUBJECT,
                    "AI Farmer Assistant - Disease Report"
            );

            intent.putExtra(
                    Intent.EXTRA_TEXT,
                    "Crop Disease Diagnostic Report generated using AI Farmer Assistant."
            );

            context.startActivity(
                    Intent.createChooser(
                            intent,
                            "Share Disease Report"
                    )
            );

        } catch (Exception e) {

            Toast.makeText(
                    context,
                    "Unable to share PDF",
                    Toast.LENGTH_SHORT
            ).show();

            e.printStackTrace();
        }
    }

// ======================================================
// Utility Method
// ======================================================

    private static void drawEmptyLine() {

        y += 12;
    }

// ======================================================
// Draw Bullet Point
// ======================================================

    private static void drawBullet(String text) {

        checkNewPage(22);

        canvas.drawCircle(
                LEFT + 4,
                y - 5,
                2,
                textPaint
        );

        canvas.drawText(
                text,
                LEFT + 15,
                y,
                textPaint
        );

        y += 20;
    }

// ======================================================
// Draw Divider
// ======================================================

    private static void drawDivider() {

        checkNewPage(15);

        canvas.drawLine(
                LEFT,
                y,
                RIGHT,
                y,
                linePaint
        );

        y += 18;
    }

// ======================================================
// Draw Small Heading
// ======================================================

    private static void drawSmallHeading(String heading) {

        checkNewPage(25);

        Paint p = new Paint(headingPaint);

        p.setTextSize(15);

        canvas.drawText(
                heading,
                LEFT,
                y,
                p
        );

        y += 22;
    }
    private static void drawCard(
            String title,
            String value,
            int backgroundColor) {

        Paint headerPaint = new Paint();
        headerPaint.setColor(backgroundColor);

        Paint titlePaint = new Paint();
        titlePaint.setColor(Color.WHITE);
        titlePaint.setFakeBoldText(true);
        titlePaint.setTextSize(16);

        Paint bodyPaint = new Paint();
        bodyPaint.setColor(Color.BLACK);
        bodyPaint.setTextSize(14);

        Paint cardPaint = new Paint();
        cardPaint.setColor(Color.WHITE);

        // Split text into wrapped lines
        String[] words = value.split(" ");

        java.util.ArrayList<String> lines = new java.util.ArrayList<>();

        StringBuilder line = new StringBuilder();

        for (String word : words) {

            String test = line + word + " ";

            if (bodyPaint.measureText(test) > (RIGHT - LEFT - 20)) {

                lines.add(line.toString());

                line = new StringBuilder(word + " ");

            } else {

                line.append(word).append(" ");
            }
        }

        if (line.length() > 0)
            lines.add(line.toString());

        int cardHeight = 40 + lines.size() * 20 + 20;

        checkNewPage(cardHeight + 10);

        // Header
        canvas.drawRect(
                LEFT,
                y,
                RIGHT,
                y + 30,
                headerPaint
        );

        canvas.drawText(
                title,
                LEFT + 10,
                y + 20,
                titlePaint
        );

        // Body
        canvas.drawRect(
                LEFT,
                y + 30,
                RIGHT,
                y + cardHeight,
                cardPaint
        );

        int textY = y + 50;

        for (String s : lines) {

            canvas.drawText(
                    s,
                    LEFT + 10,
                    textY,
                    bodyPaint
            );

            textY += 20;
        }

        y += cardHeight + 15;
    }
}