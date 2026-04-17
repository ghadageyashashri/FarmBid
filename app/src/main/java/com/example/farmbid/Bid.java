// com/farmbid/Bid.java
package com.example.farmbid;

public class Bid {
    private String merchantPhone; // unique ID for merchant
    private String merchantName;
    private int    bidAmount;
    private String cropId;        // which crop this bid is for
    private long   timestamp;     // when bid was placed

    public Bid(String merchantPhone, String merchantName,
               int bidAmount, String cropId) {
        this.merchantPhone = merchantPhone;
        this.merchantName  = merchantName;
        this.bidAmount     = bidAmount;
        this.cropId        = cropId;
        this.timestamp     = System.currentTimeMillis();
    }

    // ── Getters ──────────────────────────────────────────
    public String getMerchantPhone() { return merchantPhone; }
    public String getMerchantName()  { return merchantName;  }
    public int    getBidAmount()     { return bidAmount;     }
    public String getCropId()        { return cropId;        }
    public long   getTimestamp()     { return timestamp;     }

    // ── Setters ──────────────────────────────────────────
    public void setBidAmount(int bidAmount)   { this.bidAmount = bidAmount; }
}