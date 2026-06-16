package model;

public class Doctor {

    private int id;
    private String fullName;
    private String dob;
    private String phone;
    private String email;
    private String role;
    private String specialty;

    public Doctor() {}

    public Doctor(String fullName, String dob, String phone,
                  String email, String role, String specialty) {
        this.fullName = fullName;
        this.dob = dob;
        this.phone = phone;
        this.email = email;
        this.role = role;
        this.specialty = specialty;
    }

    // Getters and Setters
}