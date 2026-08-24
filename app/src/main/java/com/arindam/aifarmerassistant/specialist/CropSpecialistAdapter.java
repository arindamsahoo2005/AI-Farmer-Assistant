package com.arindam.aifarmerassistant.specialist;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.arindam.aifarmerassistant.R;

import java.util.List;

public class CropSpecialistAdapter extends RecyclerView.Adapter<CropSpecialistAdapter.ViewHolder> {

    private final Context context;
    private final List<CropSpecialist> specialistList;

    public CropSpecialistAdapter(Context context, List<CropSpecialist> specialistList) {
        this.context = context;
        this.specialistList = specialistList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_specialist, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        CropSpecialist specialist = specialistList.get(position);

        holder.tvName.setText(specialist.getName());
        holder.tvDesignation.setText(specialist.getDesignation());
        holder.tvAddress.setText(specialist.getAddress());

        // Call
        holder.btnCall.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:" + specialist.getPhone()));
            context.startActivity(intent);
        });

        // WhatsApp
        holder.btnWhatsapp.setOnClickListener(v -> {
            String url = "https://wa.me/91" + specialist.getWhatsapp();
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            context.startActivity(intent);
        });

        // Google Maps
        holder.btnMap.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse(specialist.getMapUrl()));
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return specialistList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvName, tvDesignation, tvAddress;
        Button btnCall, btnWhatsapp, btnMap;

        ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvName = itemView.findViewById(R.id.tvName);
            tvDesignation = itemView.findViewById(R.id.tvDesignation);
            tvAddress = itemView.findViewById(R.id.tvAddress);

            btnCall = itemView.findViewById(R.id.btnCall);
            btnWhatsapp = itemView.findViewById(R.id.btnWhatsapp);
            btnMap = itemView.findViewById(R.id.btnMap);
        }
    }
}