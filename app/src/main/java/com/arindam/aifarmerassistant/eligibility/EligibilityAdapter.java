package com.arindam.aifarmerassistant.eligibility;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.arindam.aifarmerassistant.R;

import java.util.List;

public class EligibilityAdapter extends RecyclerView.Adapter<EligibilityAdapter.ViewHolder> {

    private final List<EligibilityResult> list;

    public EligibilityAdapter(List<EligibilityResult> list) {
        this.list = list;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView scheme;
        TextView status;
        TextView reason;

        ViewHolder(View itemView) {
            super(itemView);

            scheme = itemView.findViewById(R.id.txtScheme);
            status = itemView.findViewById(R.id.txtStatus);
            reason = itemView.findViewById(R.id.txtReason);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_eligibility,
                        parent,
                        false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        EligibilityResult item = list.get(position);

        holder.scheme.setText(item.getSchemeName());

        holder.status.setText(
                item.isEligible()
                        ? "✅ Eligible"
                        : "❌ Not Eligible");

        holder.reason.setText(item.getReason());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}