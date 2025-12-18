package com.example.recycleview;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;

public class ContactRecViewAdapter extends RecyclerView.Adapter<ContactRecViewAdapter.ViewHolder> {

    private ArrayList<Contatc> contacts = new ArrayList<>();

    public ContactRecViewAdapter() { }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.contacts, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Contatc item = contacts.get(position);

        holder.txtName.setText(item.getName());
        holder.txtEmail.setText(item.getEmail());

        // Load image with Glide. If imageUrl empty, show a simple placeholder (default drawable)
        String url = item.getImageUrl();
        if (url != null && !url.isEmpty()) {
            Glide.with(holder.itemView.getContext())
                    .load(url)
                    .centerCrop()
                    .placeholder(android.R.color.darker_gray) // simple placeholder color
                    .into(holder.imgAvatar);
        } else {
            // no url — clear image or set placeholder
            Glide.with(holder.itemView.getContext())
                    .load(android.R.color.darker_gray)
                    .centerCrop()
                    .into(holder.imgAvatar);
        }

        // optional click: show name (keeps original behavior)
        holder.itemView.setOnClickListener(v ->
                android.widget.Toast.makeText(v.getContext(), "Clicked: " + item.getName(), android.widget.Toast.LENGTH_SHORT).show()
        );
    }

    @Override
    public int getItemCount() {
        return contacts.size();
    }

    public void setContacts(ArrayList<Contatc> contacts) {
        this.contacts = contacts;
        notifyDataSetChanged();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView txtName, txtEmail;
        private final ImageView imgAvatar;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtName = itemView.findViewById(R.id.txtName);
            txtEmail = itemView.findViewById(R.id.txtEmail);
            imgAvatar = itemView.findViewById(R.id.imgAvatar);
        }
    }
}
