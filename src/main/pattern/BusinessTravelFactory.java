package main.pattern;

import main.common.BusinessTicket;
import main.common.Hotel;
import main.common.PremiumHotel;
import main.common.Ticket;

public class BusinessTravelFactory implements TravelFactory {

	@Override
	public Ticket createTicket() {
		return new BusinessTicket();
	}

	@Override
	public Hotel createHotel() {
		return new PremiumHotel();
	}

}
