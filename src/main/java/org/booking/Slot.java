package org.booking;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

public class Slot {

    public LocalDate date;
    public LocalTime start;
    public LocalTime end;

    public Slot(LocalDate date, LocalTime start) {
         this.date = date;
         this.start = start;
         this.end = start.plusMinutes(30);
    }

    @Override
    public boolean equals(Object o) {
        if(!(o instanceof Slot)) return false;
        Slot s = (Slot) o;
        return date.equals(s.date) && start.equals(s.start);
    }

    @Override
    public int hashCode() {
        return Objects.hash(date,start);
    }
}
