package model;

public class Patient {
    private int id;
    private String name;
    private int age;
    private String gender;
    private String contact;
    private String address; // Added address field

    public Patient(String name, int age, String gender, String contact, String address) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.contact = contact;
        this.address = address;  // Initialize address in constructor
    }

    public Patient(int id, String name, int age, String gender, String contact, String address) {
        this(name, age, gender, contact, address);
        this.id = id;
    }

    // ✅ Add these getters to fix the error
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getContact() {
        return contact;
    }

    public String getAddress() {
        return address; // Getter for address
    }

    // Optionally, add setters if you need them
}
