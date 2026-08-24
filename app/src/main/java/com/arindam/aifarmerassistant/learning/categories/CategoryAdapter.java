package com.arindam.aifarmerassistant.learning.categories;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.arindam.aifarmerassistant.R;
import com.arindam.aifarmerassistant.learning.VideoActivity;

import java.util.List;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.ViewHolder> {

    private Context context;
    private List<CategoryItem> categoryList;

    public CategoryAdapter(Context context, List<CategoryItem> categoryList) {
        this.context = context;
        this.categoryList = categoryList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_category, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        CategoryItem item = categoryList.get(position);

        holder.title.setText(item.getTitle());
        holder.description.setText(item.getDescription());

        holder.card.setOnClickListener(v -> {

            Intent intent = new Intent(context, VideoActivity.class);

            intent.putExtra("CATEGORY", item.getTitle());

            context.startActivity(intent);

        });
    }

    @Override
    public int getItemCount() {
        return categoryList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        CardView card;
        TextView title;
        TextView description;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            card = itemView.findViewById(R.id.categoryCard);
            title = itemView.findViewById(R.id.categoryTitle);
            description = itemView.findViewById(R.id.categoryDescription);
        }
    }
}