package com.arindam.aifarmerassistant.learning;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.arindam.aifarmerassistant.R;

import java.util.List;

public class LearningAdapter extends RecyclerView.Adapter<LearningAdapter.ViewHolder> {

    private final List<LearningItem> list;

    public LearningAdapter(List<LearningItem> list) {
        this.list = list;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtTitle;
        TextView txtDescription;

        ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtTitle = itemView.findViewById(R.id.txtTitle);
            txtDescription = itemView.findViewById(R.id.txtDescription);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_learning, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        LearningItem item = list.get(position);

        holder.txtTitle.setText(item.getTitle());
        holder.txtDescription.setText(item.getDescription());

        holder.itemView.setOnClickListener(v -> {

            Context context = v.getContext();
            Intent intent;

            switch (item.getType()) {

                case "VIDEO":
                    context.startActivity(new Intent(context, VideoActivity.class));
                    break;

                case "PDF":
                    context.startActivity(new Intent(context, PdfActivity.class));
                    break;

                case "ARTICLE":
                    context.startActivity(new Intent(context, ArticleActivity.class));
                    break;

                case "SEASON":
                    context.startActivity(new Intent(context, SeasonActivity.class));
                    break;

                case "CROP":
                    intent = new Intent(context, VideoActivity.class);
                    intent.putExtra("CATEGORY", "🌾 Crop-wise Learning");
                    context.startActivity(intent);
                    break;

                case "DISEASE":
                    intent = new Intent(context, VideoActivity.class);
                    intent.putExtra("CATEGORY", "🦠 Disease Prevention");
                    context.startActivity(intent);
                    break;

                case "ORGANIC":
                    intent = new Intent(context, VideoActivity.class);
                    intent.putExtra("CATEGORY", "🌿 Organic Farming");
                    context.startActivity(intent);
                    break;

                case "AI":
                    intent = new Intent(context, VideoActivity.class);
                    intent.putExtra("CATEGORY", "🤖 AI Farming Tips");
                    context.startActivity(intent);
                    break;

                default:
                    break;
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}