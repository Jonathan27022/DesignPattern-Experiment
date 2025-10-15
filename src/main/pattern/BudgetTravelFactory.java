package main.pattern;

import main.common.BudgetHotel;
import main.common.EconomyTicket;
import main.common.Hotel;
import main.common.Ticket;

public class BudgetTravelFactory implements TravelFactory {

	@Override
	public Ticket createTicket() {
		return new EconomyTicket();
	}

	@Override
	public Hotel createHotel() {
		return new BudgetHotel();
	}

}
