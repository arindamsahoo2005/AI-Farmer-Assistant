package com.arindam.aifarmerassistant;

import android.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.arindam.aifarmerassistant.database.DiseaseHistory;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.io.File;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.ViewHolder> {

    private final List<DiseaseHistory> historyList;

    public HistoryAdapter(List<DiseaseHistory> historyList) {
        this.historyList = historyList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.history_item, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        DiseaseHistory history = historyList.get(position);

        holder.txtCrop.setText("🌱 " + history.crop);

        holder.txtDisease.setText("🦠 " + history.disease);

        SimpleDateFormat sdf = new SimpleDateFormat(
                "dd MMM yyyy hh:mm a",
                Locale.getDefault());

        holder.txtDate.setText(
                sdf.format(new Date(history.timestamp)));

        // Show full report
        holder.itemView.setOnClickListener(v -> {

            AlertDialog.Builder dialog =
                    new AlertDialog.Builder(holder.itemView.getContext());

            dialog.setTitle(history.crop);

            dialog.setMessage(history.report);

            dialog.setPositiveButton("OK", null);

            dialog.show();

        });

        // Export PDF
        holder.btnExportPdf.setOnClickListener(v -> {

            android.util.Log.d("PDF_DEBUG", "Crop = " + history.crop);
            android.util.Log.d("PDF_DEBUG", "Disease = " + history.disease);

            android.widget.Toast.makeText(
                    holder.itemView.getContext(),
                    "Crop = " + history.crop + "\nDisease = " + history.disease,
                    android.widget.Toast.LENGTH_LONG
            ).show();

            File pdf = PdfUtils.createPdf(
                    holder.itemView.getContext(),
                    history.crop,
                    history.disease,
                    history.report
            );

            PdfUtils.sharePdf(
                    holder.itemView.getContext(),
                    pdf
            );
        });
    }

    @Override
    public int getItemCount() {
        return historyList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtCrop;
        TextView txtDisease;
        TextView txtDate;
        Button btnExportPdf;

        ViewHolder(View itemView) {
            super(itemView);

            txtCrop = itemView.findViewById(R.id.txtCrop);
            txtDisease = itemView.findViewById(R.id.txtDisease);
            txtDate = itemView.findViewById(R.id.txtDate);
            btnExportPdf = itemView.findViewById(R.id.btnExportPdf);
        }
    }
}