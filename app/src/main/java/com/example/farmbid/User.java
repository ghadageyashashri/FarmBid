// com/farmbid/User.java
package com.example.farmbid;

public class User {
    private String name;
    private String phone;
    private String role;   // "FARMER" or "MERCHANT"
    private String gst;    // only for merchants

    public User(String name, String phone, String role, String gst) {
        this.name  = name;
        this.phone = phone;
        this.role  = role;
        this.gst   = gst;
    }

    public String getName()  { return name;  }
    public String getPhone() { return phone; }
    public String getRole()  { return role;  }
    public String getGst()   { return gst;   }
}