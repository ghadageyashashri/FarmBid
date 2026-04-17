// com/farmbid/CropAdapter.java
package com.example.farmbid;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class CropAdapter extends RecyclerView.Adapter<CropAdapter.CropViewHolder> {

    public interface OnBidClickListener {
        void onBidClick(Crop crop, int position);
    }

    private Context           context;
    private List<Crop>        cropList;
    private OnBidClickListener listener;
    private boolean           isMerchantView; // true → show Bid button
    private String            currentMerchantPhone;

    // Constructor for Merchant view (shows bid button + "My Bid" badge)
    public CropAdapter(Context context, List<Crop> cropList,
                       OnBidClickListener listener,
                       String currentMerchantPhone) {
        this.context              = context;
        this.cropList             = cropList;
        this.listener             = listener;
        this.isMerchantView       = true;
        this.currentMerchantPhone = currentMerchantPhone;
    }

    // Constructor for Farmer view (shows listings only, no bid button)
    public CropAdapter(Context context, List<Crop> cropList) {
        this.context        = context;
        this.cropList       = cropList;
        this.isMerchantView = false;
    }

    @NonNull
    @Override
    public CropViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_crop_card, parent, false);
        return new CropViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CropViewHolder holder, int position) {
        Crop crop = cropList.get(position);

        holder.tvCropName.setText(crop.getName());
        holder.tvPrice.setText("₹" + crop.getBasePrice());
        holder.tvQuantity.setText(crop.getQuantity() + " " + crop.getUnit());

        // Highest bid
        int highestBid = crop.getHighestBid();
        if (highestBid > 0) {
            holder.tvHighestBid.setVisibility(View.VISIBLE);
            holder.tvHighestBid.setText("Highest Bid: ₹" + highestBid);
        } else {
            holder.tvHighestBid.setVisibility(View.GONE);
        }

        // Merchant-specific UI
        if (isMerchantView && holder.btnBid != null) {
            holder.btnBid.setVisibility(View.VISIBLE);

            // Check if this merchant already placed a bid
            Bid myBid = crop.getBidByMerchant(currentMerchantPhone);
            if (myBid != null) {
                holder.btnBid.setText("Update Bid (₹" + myBid.getBidAmount() + ")");
                if (holder.tvMyBid != null) {
                    holder.tvMyBid.setVisibility(View.VISIBLE);
                    holder.tvMyBid.setText("My Bid: ₹" + myBid.getBidAmount());
                }
            } else {
                holder.btnBid.setText("Place Bid");
                if (holder.tvMyBid != null)
                    holder.tvMyBid.setVisibility(View.GONE);
            }

            holder.btnBid.setOnClickListener(v -> {
                if (listener != null) listener.onBidClick(crop, position);
            });
        } else if (holder.btnBid != null) {
            holder.btnBid.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() { return cropList.size(); }

    public void updateList(List<Crop> newList) {
        cropList.clear();
        cropList.addAll(newList);
        notifyDataSetChanged();
    }

    // ── ViewHolder ────────────────────────────────────────
    static class CropViewHolder extends RecyclerView.ViewHolder {
        TextView tvCropName, tvPrice, tvQuantity, tvHighestBid, tvMyBid;
        Button   btnBid;

        CropViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCropName   = itemView.findViewById(R.id.tvCropName);
            tvPrice      = itemView.findViewById(R.id.tvPrice);
            tvQuantity   = itemView.findViewById(R.id.tvQuantity);
            tvHighestBid = itemView.findViewById(R.id.tvHighestBid);
            tvMyBid      = itemView.findViewById(R.id.tvMyBid);   // add this view in XML
            btnBid       = itemView.findViewById(R.id.btnPlaceBid);
        }
    }
}