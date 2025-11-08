package model;

import java.sql.Date;
import java.sql.Time;

public class Appointment {
    private int id;
    private int patientId;
    private int doctorId;
    private Date date;
    private Time time;
    private String notes;

    public Appointment(int patientId, int doctorId, Date date, Time time, String notes) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
        this.time = time;
        this.notes = notes;
    }

    public Appointment(int id, int patientId, int doctorId, Date date, Time time, String notes) {
        this(patientId, doctorId, date, time, notes);
        this.id = id;
    }

    // ✅ Add these getters to fix the error
    public int getId() {
        return id;
    }

    public int getPatientId() {
        return patientId;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public Date getDate() {
        return date;
    }

    public Time getTime() {
        return time;
    }

    public String getNotes() {
        return notes;
    }
}