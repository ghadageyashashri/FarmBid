// com/farmbid/BidDialogFragment.java
package com.example.farmbid;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import java.util.List;

public class BidDialogFragment extends BottomSheetDialogFragment {

    private static final String ARG_CROP_NAME = "crop_name";
    private static final String ARG_BASE_PRICE = "base_price";
    private static final String ARG_POSITION  = "position";

    private String cropName;
    private int    basePrice;
    private int    cropPosition;
    private OnBidSubmitListener listener;

    // ── Updated interface: includes merchant details ───────
    public interface OnBidSubmitListener {
        void onBidSubmitted(int bidAmount, int position,
                            String merchantPhone, String merchantName);
    }

    public static BidDialogFragment newInstance(String cropName,
                                                int basePrice, int position) {
        BidDialogFragment frag = new BidDialogFragment();
        Bundle args = new Bundle();
        args.putString(ARG_CROP_NAME,  cropName);
        args.putInt(ARG_BASE_PRICE,    basePrice);
        args.putInt(ARG_POSITION,      position);
        frag.setArguments(args);
        return frag;
    }

    public void setOnBidSubmitListener(OnBidSubmitListener listener) {
        this.listener = listener;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            cropName     = getArguments().getString(ARG_CROP_NAME);
            basePrice    = getArguments().getInt(ARG_BASE_PRICE);
            cropPosition = getArguments().getInt(ARG_POSITION);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.dialog_bid, container, false);

        TextView tvCropName  = view.findViewById(R.id.tvDialogCropName);
        TextView tvBasePrice = view.findViewById(R.id.tvDialogBasePrice);
        EditText etBidAmount = view.findViewById(R.id.etBidAmount);
        Button   btnSubmit   = view.findViewById(R.id.btnSubmitBid);
        Button   btnCancel   = view.findViewById(R.id.btnCancelBid);

        tvCropName.setText("Crop: " + cropName);
        tvBasePrice.setText("Base Price: ₹" + basePrice + " / Quintal");

        // Pre-fill if merchant already bid
        User current = DataStore.getInstance().getCurrentUser();
        if (current != null) {
            // Find crop by position and pre-fill existing bid
            List<Crop> crops = DataStore.getInstance().getAllCrops();
            if (cropPosition < crops.size()) {
                Bid existing = crops.get(cropPosition)
                        .getBidByMerchant(current.getPhone());
                if (existing != null)
                    etBidAmount.setText(String.valueOf(existing.getBidAmount()));
            }
        }

        btnCancel.setOnClickListener(v -> dismiss());

        btnSubmit.setOnClickListener(v -> {
            String bidText = etBidAmount.getText().toString().trim();
            if (TextUtils.isEmpty(bidText)) {
                etBidAmount.setError("Enter a bid amount");
                return;
            }

            int bidAmount = Integer.parseInt(bidText);
            if (bidAmount <= basePrice) {
                etBidAmount.setError("Bid must be higher than ₹" + basePrice);
                return;
            }

            // Get merchant info from session
            String phone = current != null ? current.getPhone() : "unknown";
            String name  = current != null ? current.getName()  : "Merchant";

            if (listener != null)
                listener.onBidSubmitted(bidAmount, cropPosition, phone, name);

            Toast.makeText(getContext(),
                    "✅ Bid of ₹" + bidAmount + " placed for " + cropName + "!",
                    Toast.LENGTH_LONG).show();

            dismiss();
        });

        return view;
    }
}