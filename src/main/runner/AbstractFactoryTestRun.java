package main.runner;

import main.common.Hotel;
import main.common.Ticket;
import main.pattern.BudgetTravelFactory;
import main.pattern.TravelFactory;

public class AbstractFactoryTestRun {
	
	public static void createPackageWithFactory(TravelFactory factory) {
        Ticket ticket = factory.createTicket();
        Hotel hotel = factory.createHotel();
        System.out.println("Travel Package (from Factory) Details:");
        ticket.showTicketDetails();
        hotel.showHotelDetails();
    }
	
	public static void main(String[] args) {
        System.out.println("Abstract Factory Experiment");

        System.out.println("Naive Approach");
        main.naive.TravelPlanner naivePlanner = new main.naive.TravelPlanner();
        naivePlanner.createTravelPackage("BUDGET");
        naivePlanner.showPackage();

        System.out.println("\nPattern Approach");
        createPackageWithFactory(new BudgetTravelFactory());
    }
}
