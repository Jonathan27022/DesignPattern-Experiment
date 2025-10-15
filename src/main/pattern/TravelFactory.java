package main.pattern;

import main.common.Hotel;
import main.common.Ticket;

public interface TravelFactory {
    Ticket createTicket();
    Hotel createHotel();
}
