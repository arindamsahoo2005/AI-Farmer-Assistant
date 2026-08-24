package com.arindam.aifarmerassistant;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.arindam.aifarmerassistant.R;

import java.util.List;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.widget.PopupMenu;
import android.widget.Toast;
import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.ChatViewHolder> {
    private final List<ChatMessage> messages;

    public ChatAdapter(List<ChatMessage> messages) {
        this.messages = messages;
    }

    @Override
    public int getItemViewType(int position) {
        return messages.get(position).isUser() ? 1 : 0;
    }

    @NonNull
    @Override
    public ChatViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        int layout = viewType == 1
                ? R.layout.item_user_message
                : R.layout.item_ai_message;

        View view = LayoutInflater.from(parent.getContext())
                .inflate(layout, parent, false);

        return new ChatViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ChatViewHolder holder, int position) {

        ChatMessage chatMessage = messages.get(position);

        holder.txtMessage.setText(chatMessage.getMessage());

        SimpleDateFormat sdf =
                new SimpleDateFormat("hh:mm a", Locale.getDefault());

        holder.txtTime.setText(
                sdf.format(new Date(chatMessage.getTimestamp()))
        );
        holder.txtMessage.setOnLongClickListener(v -> {

            PopupMenu menu = new PopupMenu(v.getContext(), v);

            menu.getMenu().add("Copy");

            menu.getMenu().add("Share");

            menu.show();

            menu.setOnMenuItemClickListener(item -> {

                String text = messages.get(holder.getBindingAdapterPosition()).getMessage();

                if (item.getTitle().equals("Copy")) {

                    ClipboardManager clipboard =
                            (ClipboardManager) v.getContext()
                                    .getSystemService(Context.CLIPBOARD_SERVICE);

                    ClipData clip =
                            ClipData.newPlainText("AI Message", text);

                    clipboard.setPrimaryClip(clip);

                    Toast.makeText(
                            v.getContext(),
                            "Copied",
                            Toast.LENGTH_SHORT
                    ).show();

                } else {

                    Intent share = new Intent(Intent.ACTION_SEND);

                    share.setType("text/plain");

                    share.putExtra(Intent.EXTRA_TEXT, text);

                    v.getContext().startActivity(
                            Intent.createChooser(
                                    share,
                                    "Share using"
                            )
                    );
                }

                return true;

            });

            return true;

        });
    }

    @Override
    public int getItemCount() {
        return messages.size();
    }

    static class ChatViewHolder extends RecyclerView.ViewHolder {

        TextView txtMessage;
        TextView txtTime;

        ChatViewHolder(@NonNull View itemView) {
            super(itemView);

            txtMessage = itemView.findViewById(R.id.txtMessage);
            txtTime = itemView.findViewById(R.id.txtTime);
        }
    }
}