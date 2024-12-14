package com.projects.meditrack.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.projects.meditrack.R;
import com.projects.meditrack.models.CheckboxItem;

import java.util.List;

public class MedicinePickerAdapter extends RecyclerView.Adapter<MedicinePickerAdapter.MedicineViewHolder> {

    private final List<CheckboxItem> checkboxList;

    public MedicinePickerAdapter(List<CheckboxItem> checkboxList) {
        this.checkboxList = checkboxList;
    }

    @Override
    public MedicineViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_medicine_picker, parent, false);
        return new MedicineViewHolder(view);
    }

    @Override
    public void onBindViewHolder(MedicineViewHolder holder, int position) {
        CheckboxItem item = checkboxList.get(position);

        holder.tvMedicineName.setText(item.getName());
        holder.cbSelected.setChecked(item.isChecked());
        holder.cbSelected.setOnCheckedChangeListener((buttonView, isChecked) -> item.setChecked(isChecked));

        holder.tvCount.setText(String.valueOf(item.getCount()));
        holder.btnIncrease.setOnClickListener(v -> {
            if (item.getCount() < 3) {
                item.incrementCount();
                holder.tvCount.setText(String.valueOf(item.getCount()));
            } else {
                Toast.makeText(v.getContext(), "Max. 3 medicines are allowed", Toast.LENGTH_SHORT).show();
            }

        });

        holder.btnDecrease.setOnClickListener(v -> {
            if (item.getCount() > 0) {
                item.decrementCount();
                holder.tvCount.setText(String.valueOf(item.getCount()));
            }
        });
    }

    @Override
    public int getItemCount() {
        return checkboxList.size();
    }

    static class MedicineViewHolder extends RecyclerView.ViewHolder {
        TextView tvMedicineName, tvCount;
        CheckBox cbSelected;
        ImageButton btnIncrease, btnDecrease;

        public MedicineViewHolder(View itemView) {
            super(itemView);
            tvMedicineName = itemView.findViewById(R.id.tvMedicineName);
            cbSelected = itemView.findViewById(R.id.cbSelected);
            tvCount = itemView.findViewById(R.id.tvCount);
            btnIncrease = itemView.findViewById(R.id.btnIncrease);
            btnDecrease = itemView.findViewById(R.id.btnDecrease);
        }
    }
}
