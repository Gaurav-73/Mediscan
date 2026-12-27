package com.example.mediscan;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MedicineAdapter extends RecyclerView.Adapter<MedicineAdapter.MedicineViewHolder> {

    private final List<Medicine> medicineList;
    private final OnMedicineClickListener clickListener;
    private final OnMedicineLongClickListener longClickListener;

    // Interfaces for handling click and long-click
    public interface OnMedicineClickListener {
        void onMedicineClick(int position);
    }

    public interface OnMedicineLongClickListener {
        void onMedicineLongClick(int position);
    }

    // Constructor accepting medicine list and listeners
    public MedicineAdapter(List<Medicine> medicineList,
                           OnMedicineClickListener clickListener,
                           OnMedicineLongClickListener longClickListener) {
        this.medicineList = medicineList;
        this.clickListener = clickListener;
        this.longClickListener = longClickListener;
    }

    @NonNull
    @Override
    public MedicineViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_medicine, parent, false);
        return new MedicineViewHolder(view, clickListener, longClickListener);
    }

    @Override
    public void onBindViewHolder(@NonNull MedicineViewHolder holder, int position) {
        Medicine medicine = medicineList.get(position);
        holder.txtName.setText("Name: " + medicine.getName());
        holder.txtManufacturer.setText("Manufacturer: " + medicine.getManufacturer());
        holder.txtExpiryDate.setText("Expiry Date: " + medicine.getExpiryDate());
        holder.txtCompanyScan.setText("Company Scan: " + medicine.getCompanyScan());
        holder.txtDistributorScan.setText("Distributor Scan: " + medicine.getDistributorScan());
        holder.txtDealerScan.setText("Dealer Scan: " + medicine.getDealerScan());
    }

    @Override
    public int getItemCount() {
        return medicineList.size();
    }

    public static class MedicineViewHolder extends RecyclerView.ViewHolder {
        TextView txtName, txtManufacturer, txtExpiryDate, txtCompanyScan, txtDistributorScan, txtDealerScan;

        public MedicineViewHolder(@NonNull View itemView,
                                  OnMedicineClickListener clickListener,
                                  OnMedicineLongClickListener longClickListener) {
            super(itemView);

            txtName = itemView.findViewById(R.id.txtName);
            txtManufacturer = itemView.findViewById(R.id.txtManufacturer);
            txtExpiryDate = itemView.findViewById(R.id.txtExpiryDate);
            txtCompanyScan = itemView.findViewById(R.id.txtCompanyScan);
            txtDistributorScan = itemView.findViewById(R.id.txtDistributorScan);
            txtDealerScan = itemView.findViewById(R.id.txtDealerScan);

            // Handle single click
            itemView.setOnClickListener(v -> {
                if (clickListener != null && getAdapterPosition() != RecyclerView.NO_POSITION) {
                    clickListener.onMedicineClick(getAdapterPosition());
                }
            });

            // Handle long click
            itemView.setOnLongClickListener(v -> {
                if (longClickListener != null && getAdapterPosition() != RecyclerView.NO_POSITION) {
                    longClickListener.onMedicineLongClick(getAdapterPosition());
                }
                return true; // Indicate the event was handled
            });
        }
    }
}
