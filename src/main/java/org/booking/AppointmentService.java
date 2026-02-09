package org.booking;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class AppointmentService {

    public synchronized String bookAppointment(Doctor doctor, Patient patient, Slot slot)  {

        // check if patient already booked same doctor same day
        for(Appointment appt: doctor.bookedSlots.values()) {
            if(appt.patient.id.equals(patient.id)
            && appt.slot.date.equals(slot.date)) {
                return "Patient already booked with this docotr today";
            }
        }

        if(!doctor.bookedSlots.containsKey(slot)) {
            Appointment appointment = new Appointment(doctor,patient,slot);
            doctor.bookedSlots.put(slot,appointment);
            return "Appointment booked successfully";
        }

        doctor.waitlist
                .computeIfAbsent(slot, k -> new LinkedList<>())
                .add(patient);
        return "Slot full. Added to waitlist";
    }

    public synchronized String cancelAppointment (Doctor doctor,Slot slot) {
        Appointment removed = doctor.bookedSlots.remove(slot);

        if(removed == null) {
            return "No appointment exists";
        }

        Queue<Patient> queue = doctor.waitlist.get(slot);
        if(queue !=null && !queue.isEmpty()) {
            Patient next = queue.poll();
            doctor.bookedSlots.put(slot,new Appointment(doctor,next,slot));
        }
        return "Appointment cancelled";

    }

    public List<Appointment> getDoctorAppointment(Doctor docotr, LocalDate date) {
        List<Appointment> result = new ArrayList<>();
        for(Appointment appt : docotr.bookedSlots.values()) {
            if(appt.slot.date.equals(date)) {
                result.add(appt);
            }
        }
        return result;
    }

}
