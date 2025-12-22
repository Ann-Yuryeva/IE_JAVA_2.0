package ru.netology;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


class TicketManagerTest {
    TicketRepository repo = new TicketRepository();
    TicketManager manager = new TicketManager(repo);

    @Test
    public void FindFlightFromTo() {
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
    public void NoFindFlights() {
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
    public void FindMinTimeAndPrice() {
        Ticket ticket1 = new Ticket(1, 17000, "SVO", "SAW", 80);
        Ticket ticket2 = new Ticket(2, 6800, "SVO", "SAW", 90);

        manager.add(ticket1);
        manager.add(ticket2);


        Ticket[] expected = {ticket2, ticket1};
        Ticket[] actual = manager.findAll("SVO", "SAW");
        assertArrayEquals(expected, actual);
    }

}