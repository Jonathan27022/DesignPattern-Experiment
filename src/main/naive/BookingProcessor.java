package main.naive;

import main.common.Booking;
import main.common.FlightBooking;
import main.common.HotelBooking;

public class BookingProcessor {
	public Booking createBooking(String type) {
		if ("HOTEL".equalsIgnoreCase(type)) {
            return new HotelBooking();
        } else if ("FLIGHT".equalsIgnoreCase(type)) {
            return new FlightBooking();
        }
        return null;
	}
}
