// com/farmbid/Crop.java
package com.example.farmbid;

import java.util.ArrayList;
import java.util.List;

public class Crop {
    private String id;          // unique crop identifier
    private String name;
    private String farmerPhone;
    private int    basePrice;
    private int    quantity;
    private String unit;        // "Quintal", "Kg", etc.
    private String imageUrl;    // optional

    // ── Bid tracking (replaces old `int highestBid`) ──────
    private List<Bid> bids = new ArrayList<>();

    // ── Constructor ───────────────────────────────────────
    public Crop(String id, String name, String farmerPhone,
                int basePrice, int quantity, String unit) {
        this.id          = id;
        this.name        = name;
        this.farmerPhone = farmerPhone;
        this.basePrice   = basePrice;
        this.quantity    = quantity;
        this.unit        = unit;
    }

    // ── Bid helpers ───────────────────────────────────────

    /**
     * Place or update a bid.
     * If this merchant already bid on this crop, replace with new amount.
     */
    public void placeBid(String merchantPhone, String merchantName, int amount) {
        // Remove existing bid from same merchant (update bid)
        bids.removeIf(b -> b.getMerchantPhone().equals(merchantPhone));
        bids.add(new Bid(merchantPhone, merchantName, amount, this.id));
    }

    /** Returns the highest bid amount across all merchants, or 0 if no bids. */
    public int getHighestBid() {
        int max = 0;
        for (Bid b : bids) {
            if (b.getBidAmount() > max) max = b.getBidAmount();
        }
        return max;
    }

    /** Returns the Bid object placed by a specific merchant, or null. */
    public Bid getBidByMerchant(String merchantPhone) {
        for (Bid b : bids) {
            if (b.getMerchantPhone().equals(merchantPhone)) return b;
        }
        return null;
    }

    /** Returns true if this merchant has already placed a bid. */
    public boolean hasBidFromMerchant(String merchantPhone) {
        return getBidByMerchant(merchantPhone) != null;
    }

    // ── Standard Getters / Setters ────────────────────────
    public String getId()          { return id;          }
    public String getName()        { return name;        }
    public String getFarmerPhone() { return farmerPhone; }
    public int    getBasePrice()   { return basePrice;   }
    public int    getQuantity()    { return quantity;    }
    public String getUnit()        { return unit;        }
    public List<Bid> getBids()     { return bids;        }
    public String getImageUrl()    { return imageUrl;    }
    public void   setImageUrl(String url) { this.imageUrl = url; }
}