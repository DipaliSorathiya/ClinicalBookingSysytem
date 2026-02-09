package org.booking;

import java.time.LocalDate;
import java.time.LocalTime;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {

        Doctor doctor = new Doctor("D1","Dr. Mehta","Orthopedic");
        Patient p1 = new Patient("P1","Aman");
        Patient p2 = new Patient("P2","Neha");

        Slot slot = new Slot(LocalDate.now(), LocalTime.of(10,0));

        AppointmentService service = new AppointmentService();
        System.out.println(service.bookAppointment(doctor,p1,slot));
        System.out.println(service.bookAppointment(doctor,p2,slot));
        System.out.println(service.cancelAppointment(doctor,slot));
    }
}