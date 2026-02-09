package org.booking;

import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

public class Doctor {

    public String id;
    public String name;
    public String specialization;

    public Map<Slot,Appointment> bookedSlots = new HashMap<>();
    public Map<Slot, Queue<Patient>> waitlist = new HashMap<>();

    public Doctor(String id,String name,String specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
    }
}
