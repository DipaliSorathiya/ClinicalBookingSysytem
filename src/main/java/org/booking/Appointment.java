package org.booking;

public class Appointment {

    public Doctor doctor;
    public Patient patient;
    public Slot slot;

    public Appointment(Doctor docotor, Patient patient,Slot slot) {
        this.doctor = doctor;
        this.patient = patient;
        this.slot  = slot;
    }
}
