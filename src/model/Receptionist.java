package model;

public class Receptionist {
    private int userId;
    private String name;
    private String contact;

    public Receptionist(int userId, String name, String contact) {
        this.userId = userId;
        this.name = name;
        this.contact = contact;
    }

    public int getUserId() { return userId; }
    public String getName() { return name; }
    public String getContact() { return contact; }
}
