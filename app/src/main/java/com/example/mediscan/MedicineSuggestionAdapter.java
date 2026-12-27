package com.example.mediscan;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MedicineSuggestionAdapter extends RecyclerView.Adapter<MedicineSuggestionAdapter.ViewHolder> {

    private final List<Medicine> medicines;

    public MedicineSuggestionAdapter(List<Medicine> medicines) {
        this.medicines = medicines;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_medicine_1, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Medicine medicine = medicines.get(position);
        holder.textName.setText(medicine.getName());
        holder.textDescription.setText(medicine.getDescription());
        holder.textSideEffects.setText("Side Effects: " + medicine.getSideEffects());
        holder.textDosage.setText("Dosage: " + medicine.getDosage());
    }

    @Override
    public int getItemCount() {
        return medicines.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textName, textDescription, textSideEffects, textDosage;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            textName = itemView.findViewById(R.id.textName);
            textDescription = itemView.findViewById(R.id.textDescription);
            textSideEffects = itemView.findViewById(R.id.textSideEffects);
            textDosage = itemView.findViewById(R.id.textDosage);
        }
    }
}
