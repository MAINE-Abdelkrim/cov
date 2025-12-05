package com.mooriIt.covoitapp.models;

public class User {
    public String uid;
    public String name;
    public String email;
    public String phone;
    public String role; // "driver" or "passenger"
    public String photoUrl;

    public User() {
        // Default constructor required for calls to DataSnapshot.getValue(User.class)
    }

    public User(String uid, String name, String email, String phone, String role, String photoUrl) {
        this.uid = uid;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.role = role;
        this.photoUrl = photoUrl;
    }
}
