package main.runner;

import main.common.Booking;

public class FactoryTestRun {
	public static void main(String[] args) {
		System.out.println("Factory Pattern Experiment");
		
		main.naive.BookingProcessor naiveProcessor = new main.naive.BookingProcessor();
        Booking hotelBooking1 = naiveProcessor.createBooking("HOTEL");
        hotelBooking1.createBooking();
        
        main.pattern.BookingFactory factory = new main.pattern.BookingFactory();
        Booking hotelBooking2 = factory.createBooking("HOTEL");
        hotelBooking2.createBooking();
	}
}
