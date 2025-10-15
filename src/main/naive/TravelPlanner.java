package main.naive;

import main.common.BudgetHotel;
import main.common.BusinessTicket;
import main.common.EconomyTicket;
import main.common.Hotel;
import main.common.PremiumHotel;
import main.common.Ticket;

public class TravelPlanner {
	private Ticket ticket;
    private Hotel hotel;

    public void createTravelPackage(String packageType) {
        if ("BUDGET".equalsIgnoreCase(packageType)) {
            this.ticket = new EconomyTicket();
            this.hotel = new BudgetHotel();
        } else if ("BUSINESS".equalsIgnoreCase(packageType)) {
            this.ticket = new BusinessTicket();
            this.hotel = new PremiumHotel();
        }
    }

    public void showPackage() {
        System.out.println("Travel Package Details:");
        if (ticket != null && hotel != null) {
            ticket.showTicketDetails();
            hotel.showHotelDetails();
        }
    }
}
