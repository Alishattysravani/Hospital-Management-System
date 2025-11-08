package model;

public class Doctor {
    private int userId;
    private int doctorId;
    private String name;
    private String specialization;
    private String contact;
    private User user; // Reference to the User class to get username

    // Constructor with User object included
    public Doctor(int userId, String name, String specialization, String contact) {
        this.userId = userId;
        this.name = name;
        this.specialization = specialization;
        this.contact = contact;
        this.user = new User(userId, "", "", "doctor"); // Create a new User with the role "doctor"
    }

    // Getter for username through the User class
    public String getUsername() {
        return user.getUsername();
    }

    // Getter for userId
    public int getUserId() {
        return userId;
    }

    // Getter for doctorId
    public int getDoctorId() {
        return doctorId;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Getter for specialization
    public String getSpecialization() {
        return specialization;
    }

    // Getter for contact
    public String getContact() {
        return contact;
    }

    // Setter for userId
    public void setUserId(int userId) {
        this.userId = userId;
    }

    // Setter for doctorId
    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Setter for specialization
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    // Setter for contact
    public void setContact(String contact) {
        this.contact = contact;
    }

    // Setter for user (if needed)
    public void setUser(User user) {
        this.user = user;
    }
}
