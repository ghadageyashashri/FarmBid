// com/farmbid/DataStore.java
package com.example.farmbid;

import java.util.ArrayList;
import java.util.List;

/**
 * Singleton in-memory store.
 * Holds all crops and registered users for the app session.
 */
public class DataStore {

    private static DataStore instance;

    private List<Crop> crops = new ArrayList<>();
    private List<User> users = new ArrayList<>();

    // Currently logged-in user (set after login/signup)
    private User currentUser = null;

    private DataStore() {
        seedDummyData();
    }

    public static DataStore getInstance() {
        if (instance == null) instance = new DataStore();
        return instance;
    }

    // ── Seed dummy crops ──────────────────────────────────
    private void seedDummyData() {
        crops.add(new Crop("c1", "Wheat",     "9876543210", 2000, 50,  "Quintal"));
        crops.add(new Crop("c2", "Rice",      "9876543210", 3500, 30,  "Quintal"));
        crops.add(new Crop("c3", "Sugarcane", "9123456780", 1500, 100, "Quintal"));
        crops.add(new Crop("c4", "Soybean",   "9123456780", 4200, 20,  "Quintal"));

        // Seed a dummy farmer + merchant user
        users.add(new User("Ramesh Kumar",  "9876543210", "FARMER",   ""));
        users.add(new User("Suresh Trader", "9000011111", "MERCHANT", "GST123456"));
    }

    // ── Crop operations ───────────────────────────────────
    public List<Crop> getAllCrops()               { return crops; }
    public void       addCrop(Crop c)             { crops.add(c); }

    /** Returns all crops listed by a specific farmer. */
    public List<Crop> getCropsByFarmer(String farmerPhone) {
        List<Crop> result = new ArrayList<>();
        for (Crop c : crops)
            if (c.getFarmerPhone().equals(farmerPhone)) result.add(c);
        return result;
    }

    /** Returns all crops on which a merchant has placed a bid. */
    public List<Crop> getCropsWithBidByMerchant(String merchantPhone) {
        List<Crop> result = new ArrayList<>();
        for (Crop c : crops)
            if (c.hasBidFromMerchant(merchantPhone)) result.add(c);
        return result;
    }

    // ── User operations ───────────────────────────────────
    public List<User> getUsers()                  { return users; }
    public void       addUser(User u)             { users.add(u); }

    public boolean isPhoneRegistered(String phone) {
        for (User u : users)
            if (u.getPhone().equals(phone)) return true;
        return false;
    }

    public User getUserByPhone(String phone) {
        for (User u : users)
            if (u.getPhone().equals(phone)) return u;
        return null;
    }

    // ── Session ───────────────────────────────────────────
    public User getCurrentUser()           { return currentUser;  }
    public void setCurrentUser(User user)  { currentUser = user;  }
}