package ru.netology;

import lombok.Getter;
import lombok.Setter;

import java.util.Comparator;


@Setter
@Getter
public class Ticket implements Comparable<Ticket> {
    public int id;
    public int price;
    public String from;
    public String to;
    public int durationFlightInMin;

    public Ticket(int id, int price, String from, String to, int durationFlightInMin) {
        this.id = id;
        this.price = price;
        this.from = from;
        this.to = to;
        this.durationFlightInMin = durationFlightInMin;
    }


    @Override
    public int compareTo(Ticket o) {
        return Integer.compare(this.price, o.price);
    }

    public static class TicketTimeComparator implements Comparator<Ticket> {
        @Override
        public int compare(Ticket t1, Ticket t2) {
            return Integer.compare(t1.getDurationFlightInMin(), t2.getDurationFlightInMin());
        }
    }
    public static class TicketTimeDescComparator implements Comparator<Ticket> {
        @Override
        public int compare(Ticket t1, Ticket t2) {
            return Integer.compare(t2.getDurationFlightInMin(), t1.getDurationFlightInMin());
        }
    }

}
