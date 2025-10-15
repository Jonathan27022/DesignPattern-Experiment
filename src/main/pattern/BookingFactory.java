package main.pattern;

import main.common.Booking;
import main.common.FlightBooking;
import main.common.HotelBooking;

public class BookingFactory {
	public Booking createBooking(String type) {
        if ("HOTEL".equalsIgnoreCase(type)) {
            return new HotelBooking();
        } else if ("FLIGHT".equalsIgnoreCase(type)) {
            return new FlightBooking();
        }
        return null;
    }
}
