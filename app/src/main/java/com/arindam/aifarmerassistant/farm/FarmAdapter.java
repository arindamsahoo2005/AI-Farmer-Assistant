package com.arindam.aifarmerassistant.farm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.arindam.aifarmerassistant.R;
import com.google.android.material.button.MaterialButton;

import java.util.List;
import com.bumptech.glide.Glide;
import android.widget.ImageView;

public class FarmAdapter extends RecyclerView.Adapter<FarmAdapter.ViewHolder> {

    private final List<FarmModel> farmList;
    private final FarmClickListener listener;

    public FarmAdapter(List<FarmModel> farmList,
                       FarmClickListener listener) {
        this.farmList = farmList;
        this.listener = listener;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgFarm;

        TextView txtFarmName;
        TextView txtCrop;
        TextView txtArea;
        TextView txtSoil;

        MaterialButton btnView;
        MaterialButton btnEdit;
        MaterialButton btnDelete;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            imgFarm = itemView.findViewById(R.id.imgFarm);

            txtFarmName = itemView.findViewById(R.id.txtFarmName);
            txtCrop = itemView.findViewById(R.id.txtCrop);
            txtArea = itemView.findViewById(R.id.txtArea);
            txtSoil = itemView.findViewById(R.id.txtSoil);

            btnView = itemView.findViewById(R.id.btnView);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_farm,
                        parent,
                        false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(

            @NonNull ViewHolder holder,
            int position) {

        FarmModel farm = farmList.get(position);

        holder.txtFarmName.setText(farm.getFarmName());
        holder.txtCrop.setText("🌾 Crop : " + farm.getCrop());
        holder.txtArea.setText("📏 Area : " + farm.getArea());
        holder.txtSoil.setText("🟤 Soil : " + farm.getSoil());

        holder.btnView.setOnClickListener(v ->
                listener.onFarmClick(farm));

        holder.btnEdit.setOnClickListener(v ->
                listener.onEditClick(farm));

        holder.btnDelete.setOnClickListener(v ->
                listener.onDeleteClick(farm));
        Glide.with(holder.itemView.getContext())
                .load(farm.getImageUrl())
                .placeholder(R.drawable.ic_farm_placeholder)
                .error(R.drawable.ic_farm_placeholder)
                .centerCrop()
                .into(holder.imgFarm);
    }

    @Override
    public int getItemCount() {
        return farmList.size();
    }

}