package com.example.contactmanager.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.contactmanager.R;
import com.example.contactmanager.model.Contact;

import java.util.ArrayList;
import java.util.List;

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.VH> implements Filterable {
    private final List<Contact> original;
    private final List<Contact> visible;

    public ContactAdapter(List<Contact> data) {
        this.original = new ArrayList<>(data);
        this.visible  = new ArrayList<>(data);
    }

    public void replaceAll(List<Contact> data) {
        original.clear(); original.addAll(data);
        visible.clear();  visible.addAll(data);
        notifyDataSetChanged();
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_contact, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int pos) {
        Contact c = visible.get(pos);
        h.txtName.setText(c.getName());
        h.txtPhone.setText(c.getPhone());
        h.txtEmail.setText(c.getEmail());
    }

    @Override public int getItemCount() { return visible.size(); }

    @Override
    public Filter getFilter() {
        return new Filter() {
            @Override protected FilterResults performFiltering(CharSequence q) {
                String key = q == null ? "" : q.toString().toLowerCase().trim();
                ArrayList<Contact> out = new ArrayList<>();
                if (key.isEmpty()) {
                    out.addAll(original);
                } else {
                    for (Contact c : original) {
                        if (c.getName().toLowerCase().contains(key)) out.add(c);
                    }
                }
                FilterResults res = new FilterResults();
                res.values = out;
                res.count  = out.size();
                return res;
            }

            @Override protected void publishResults(CharSequence constraint, FilterResults results) {
                visible.clear();
                //noinspection unchecked
                visible.addAll((List<Contact>) results.values);
                notifyDataSetChanged();
            }
        };
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView txtName, txtPhone, txtEmail;
        ImageView avatar;
        VH(@NonNull View v) {
            super(v);
            avatar   = v.findViewById(R.id.imgAvatar);
            txtName  = v.findViewById(R.id.txtName);
            txtPhone = v.findViewById(R.id.txtPhone);
            txtEmail = v.findViewById(R.id.txtEmail);
        }
    }
}
