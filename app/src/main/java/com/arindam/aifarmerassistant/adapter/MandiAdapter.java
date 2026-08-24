package com.arindam.aifarmerassistant.adapter;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.arindam.aifarmerassistant.R;
import com.arindam.aifarmerassistant.Mandi;
import com.google.android.material.button.MaterialButton;

import java.util.List;

public class MandiAdapter extends RecyclerView.Adapter<MandiAdapter.ViewHolder> {

    private final Context context;
    private final List<Mandi> mandiList;

    public MandiAdapter(Context context, List<Mandi> mandiList) {
        this.context = context;
        this.mandiList = mandiList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_mandi, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Mandi mandi = mandiList.get(position);

        holder.txtMandiName.setText(mandi.getMandiName());
        holder.txtDistrict.setText(mandi.getDistrict());

        holder.txtDistance.setText(
                "Distance : " +
                        String.format("%.1f", mandi.getDistanceKm()) +
                        " km");

        holder.txtPrice.setText(
                "Today's Price : ₹" +
                        mandi.getCropPrice());

        holder.txtTransport.setText(
                "Transport : ₹" +
                        mandi.getTransportCost());

        holder.txtProfit.setText(
                "Net Profit : ₹" +
                        mandi.getNetProfit());

        if (mandi.isFavourite()) {
            holder.btnFavorite.setImageResource(R.drawable.ic_favorite);
        } else {
            holder.btnFavorite.setImageResource(R.drawable.ic_favorite_border);
        }

        holder.btnFavorite.setOnClickListener(v -> {

            mandi.setFavourite(!mandi.isFavourite());

            notifyItemChanged(position);

        });

        holder.btnCall.setOnClickListener(v -> {

            Intent intent = new Intent(
                    Intent.ACTION_DIAL,
                    Uri.parse("tel:" + mandi.getPhoneNumber())
            );

            context.startActivity(intent);

        });

        holder.btnNavigate.setOnClickListener(v -> {

            Uri uri = Uri.parse(
                    "google.navigation:q="
                            + mandi.getLatitude()
                            + ","
                            + mandi.getLongitude());

            Intent mapIntent = new Intent(Intent.ACTION_VIEW, uri);

            mapIntent.setPackage("com.google.android.apps.maps");

            context.startActivity(mapIntent);

        });

    }

    @Override
    public int getItemCount() {
        return mandiList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtMandiName;
        TextView txtDistrict;
        TextView txtDistance;
        TextView txtPrice;
        TextView txtTransport;
        TextView txtProfit;

        ImageButton btnFavorite;

        MaterialButton btnCall;
        MaterialButton btnNavigate;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtMandiName = itemView.findViewById(R.id.txtMandiName);
            txtDistrict = itemView.findViewById(R.id.txtDistrict);
            txtDistance = itemView.findViewById(R.id.txtDistance);
            txtPrice = itemView.findViewById(R.id.txtPrice);
            txtTransport = itemView.findViewById(R.id.txtTransport);
            txtProfit = itemView.findViewById(R.id.txtProfit);

            btnFavorite = itemView.findViewById(R.id.btnFavorite);

            btnCall = itemView.findViewById(R.id.btnCall);
            btnNavigate = itemView.findViewById(R.id.btnNavigate);
        }
    }
}