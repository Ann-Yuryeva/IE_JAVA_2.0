package ru.netology;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


class TicketManagerTest {
    TicketRepository repo = new TicketRepository();
    TicketManager manager = new TicketManager(repo);

    @Test
    public void findFlightFromTo() {
        Ticket ticket1 = new Ticket(1, 17000, "VKO", "IST", 270);
        Ticket ticket2 = new Ticket(2, 6800, "SVO", "ULY", 90);
        Ticket ticket3 = new Ticket(3, 13000, "SVO", "SAW", 270);
        Ticket ticket4 = new Ticket(4, 7000, "DLM", "IST", 90);

        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);
        manager.add(ticket4);

        Ticket[] expected = {ticket3};
        Ticket[] actual = manager.findAll("SVO", "SAW");

        assertArrayEquals(expected, actual);
    }

    @Test
    public void noFindFlights() {
        Ticket ticket1 = new Ticket(1, 17000, "VKO", "IST", 270);
        Ticket ticket2 = new Ticket(2, 6800, "SVO", "ULY", 90);
        Ticket ticket3 = new Ticket(3, 13000, "SVO", "SAW", 270);
        Ticket ticket4 = new Ticket(4, 7000, "DLM", "IST", 90);

        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);
        manager.add(ticket4);

        Ticket[] expected = {};
        Ticket[] actual = manager.findAll("SVO", "IST");
        assertArrayEquals(expected, actual);
    }

    @Test
    public void findMindPrice() {
        Ticket ticket1 = new Ticket(1, 17000, "SVO", "SAW", 80);
        Ticket ticket2 = new Ticket(2, 6800, "SVO", "SAW", 90);

        manager.add(ticket1);
        manager.add(ticket2);


        Ticket[] expected = {ticket2, ticket1};
        Ticket[] actual = manager.findAll("SVO", "SAW");
        assertArrayEquals(expected, actual);
    }

    @Test
    public void findMinDurationASC() {
        Ticket ticket1 = new Ticket(1, 17000, "VKO", "SAW", 270);
        Ticket ticket2 = new Ticket(2, 6800, "VKO", "SAW", 271);
        Ticket ticket3 = new Ticket(3, 13000, "VKO", "SAW", 270);
        Ticket ticket4 = new Ticket(4, 7000, "VKO", "SAW", 269);

        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);
        manager.add(ticket4);

        Ticket[] expected = {ticket4, ticket1, ticket3,ticket2 };
        Ticket[] actual = manager.findAll2("VKO", "SAW",new Ticket.TicketTimeComparator());
        assertArrayEquals(expected, actual);
    }
    @Test
    public void findMaxDurationDESC() {
        Ticket ticket1 = new Ticket(1, 17000, "VKO", "SAW", 270);
        Ticket ticket2 = new Ticket(2, 6800, "VKO", "SAW", 271);
        Ticket ticket3 = new Ticket(3, 13000, "VKO", "SAW", 270);
        Ticket ticket4 = new Ticket(4, 7000, "VKO", "SAW", 269);

        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);
        manager.add(ticket4);

        Ticket[] expected = {ticket2, ticket1, ticket3, ticket4};
        Ticket[] actual = manager.findAll2("VKO", "SAW",new Ticket.TicketTimeDescComparator());
        assertArrayEquals(expected, actual);
    }
}