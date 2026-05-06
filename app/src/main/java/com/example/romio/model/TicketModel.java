package com.example.romio.model;


public class TicketModel {
    private String name, email, mobile, dob, gender, emergency, upi, travellers, idproof, comments, packagename, price;

    public TicketModel() {}  // Required for Firestore

    public TicketModel(String name, String email, String mobile, String dob, String gender, String emergency,
                       String upi, String travellers, String idproof, String comments, String packagename, String price) {
        this.name = name;
        this.email = email;
        this.mobile = mobile;
        this.dob = dob;
        this.gender = gender;
        this.emergency = emergency;
        this.upi = upi;
        this.travellers = travellers;
        this.idproof = idproof;
        this.comments = comments;
        this.packagename = packagename;
        this.price = price;
    }

    // Getters only (optional: add setters if needed)
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getMobile() { return mobile; }
    public String getDob() { return dob; }
    public String getGender() { return gender; }
    public String getEmergency() { return emergency; }
    public String getUpi() { return upi; }
    public String getTravellers() { return travellers; }
    public String getIdproof() { return idproof; }
    public String getComments() { return comments; }
    public String getPackagename() { return packagename; }
    public String getPrice() { return price; }
}
