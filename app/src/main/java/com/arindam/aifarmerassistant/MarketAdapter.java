package com.arindam.aifarmerassistant.market;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.arindam.aifarmerassistant.R;

import java.util.List;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

public class MarketAdapter extends RecyclerView.Adapter<MarketAdapter.ViewHolder> {

    private final List<MarketItem> marketList;

    public MarketAdapter(List<MarketItem> marketList) {
        this.marketList = marketList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.market_item, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Animation animation = AnimationUtils.loadAnimation(
                holder.itemView.getContext(),
                R.anim.item_animation);

        holder.itemView.startAnimation(animation);

        MarketItem item = marketList.get(position);

        holder.crop.setText(item.getCommodity());

        holder.market.setText("Market : " + item.getMarket());

        holder.price.setText(
                "₹" + item.getModalPrice());

        holder.state.setText(
                item.getDistrict() + ", " + item.getState());

        holder.date.setText(item.getArrivalDate());

    }

    @Override
    public int getItemCount() {
        return marketList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView crop;
        TextView market;
        TextView state;
        TextView price;
        TextView date;

        ViewHolder(@NonNull View itemView) {

            super(itemView);

            crop = itemView.findViewById(R.id.cropName);

            market = itemView.findViewById(R.id.marketName);

            state = itemView.findViewById(R.id.stateName);

            price = itemView.findViewById(R.id.priceName);

            date = itemView.findViewById(R.id.dateName);

        }

    }

}