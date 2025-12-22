package ru.netology;

import static java.lang.Character.getName;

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


    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getDurationFlightInMin() {
        return durationFlightInMin;
    }

    public void setDurationFlightInMin(int durationFlightInMin) {
        this.durationFlightInMin = durationFlightInMin;
    }

    @Override
    public int compareTo(Ticket o) {
        return Integer.compare(this.price, o.price);
    }
}
