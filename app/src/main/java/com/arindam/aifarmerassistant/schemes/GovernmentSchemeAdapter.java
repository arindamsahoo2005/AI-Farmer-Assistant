package com.arindam.aifarmerassistant.schemes;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.arindam.aifarmerassistant.R;

import java.util.ArrayList;
import java.util.List;

public class GovernmentSchemeAdapter extends RecyclerView.Adapter<GovernmentSchemeAdapter.ViewHolder> implements Filterable {

    private final Context context;
    private final List<GovernmentScheme> schemeList;
    private final List<GovernmentScheme> schemeListFull;

    public GovernmentSchemeAdapter(Context context, List<GovernmentScheme> schemeList) {
        this.context = context;
        this.schemeList = schemeList;
        this.schemeListFull = new ArrayList<>(schemeList);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_scheme, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        GovernmentScheme scheme = schemeList.get(position);

        holder.tvSchemeName.setText(scheme.getName());

        holder.tvBenefit.setText("💰 Benefit\n" + scheme.getBenefit());

        holder.tvEligibility.setText("✅ Eligibility\n" + scheme.getEligibility());

        holder.tvDocuments.setText("📄 Documents\n" + scheme.getDocuments());

        holder.tvDetails.setText("📝 " + scheme.getDetails());

        holder.tvCategory.setText("📂 Category : " + scheme.getCategory());

        holder.tvStatus.setText("🟢 Status : " + scheme.getStatus());

        holder.tvUpdated.setText("📅 Last Updated : " + scheme.getLastUpdated());

        // Apply Now
        holder.btnApply.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse(scheme.getApplyLink()));
            context.startActivity(intent);
        });

        // More Details
        holder.btnMore.setOnClickListener(v -> {

            String message =
                    "💰 Benefit\n\n"
                            + scheme.getBenefit()

                            + "\n\n✅ Eligibility\n\n"
                            + scheme.getEligibility()

                            + "\n\n📄 Documents\n\n"
                            + scheme.getDocuments()

                            + "\n\n📝 Details\n\n"
                            + scheme.getDetails()

                            + "\n\n📂 Category\n\n"
                            + scheme.getCategory()

                            + "\n\n🟢 Status\n\n"
                            + scheme.getStatus()

                            + "\n\n📅 Last Updated\n\n"
                            + scheme.getLastUpdated();

            new AlertDialog.Builder(context)
                    .setTitle(scheme.getName())
                    .setMessage(message)
                    .setPositiveButton("Close", null)
                    .show();
        });

        // Share
        holder.btnShare.setOnClickListener(v -> {

            Intent shareIntent = new Intent(Intent.ACTION_SEND);

            shareIntent.setType("text/plain");

            String shareText =
                    "🇮🇳 " + scheme.getName()

                            + "\n\n💰 Benefit:\n"
                            + scheme.getBenefit()

                            + "\n\n✅ Eligibility:\n"
                            + scheme.getEligibility()

                            + "\n\n📄 Documents:\n"
                            + scheme.getDocuments()

                            + "\n\n🌐 Apply Here:\n"
                            + scheme.getApplyLink();

            shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);

            context.startActivity(Intent.createChooser(shareIntent,
                    "Share Scheme"));
        });

        // Favorite (Temporary)
        holder.btnFavorite.setOnClickListener(v -> {

            new AlertDialog.Builder(context)
                    .setTitle("Favorite")
                    .setMessage("Favorite feature will be added in the next phase.")
                    .setPositiveButton("OK", null)
                    .show();

        });

    }

    @Override
    public int getItemCount() {
        return schemeList.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvSchemeName;
        TextView tvBenefit;
        TextView tvEligibility;
        TextView tvDocuments;
        TextView tvDetails;
        TextView tvCategory;
        TextView tvStatus;
        TextView tvUpdated;

        Button btnApply;
        Button btnMore;
        Button btnShare;
        Button btnFavorite;

        ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvSchemeName = itemView.findViewById(R.id.tvSchemeName);
            tvBenefit = itemView.findViewById(R.id.tvBenefit);
            tvEligibility = itemView.findViewById(R.id.tvEligibility);
            tvDocuments = itemView.findViewById(R.id.tvDocuments);
            tvDetails = itemView.findViewById(R.id.tvDetails);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            tvUpdated = itemView.findViewById(R.id.tvUpdated);

            btnApply = itemView.findViewById(R.id.btnApply);
            btnMore = itemView.findViewById(R.id.btnMore);
            btnShare = itemView.findViewById(R.id.btnShare);
            btnFavorite = itemView.findViewById(R.id.btnFavorite);
        }
    }

    @Override
    public Filter getFilter() {
        return schemeFilter;
    }

    private final Filter schemeFilter = new Filter() {

        @Override
        protected FilterResults performFiltering(CharSequence constraint) {

            List<GovernmentScheme> filteredList = new ArrayList<>();

            if (constraint == null || constraint.length() == 0) {

                filteredList.addAll(schemeListFull);

            } else {

                String filterPattern = constraint.toString()
                        .toLowerCase()
                        .trim();

                for (GovernmentScheme item : schemeListFull) {

                    if (item.getName().toLowerCase().contains(filterPattern)
                            || item.getCategory().toLowerCase().contains(filterPattern)) {

                        filteredList.add(item);
                    }
                }
            }

            FilterResults results = new FilterResults();
            results.values = filteredList;

            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint,
                                      FilterResults results) {

            schemeList.clear();
            schemeList.addAll((List<GovernmentScheme>) results.values);

            notifyDataSetChanged();
        }
    };
}