package main.naive;

import java.util.Date;

public class FlightBooking {
	private String origin;
    private String destination;
    private Date departureDate;
    private boolean hasInsurance;
    private int extraBaggageWeight; 
    private String inFlightMeal;
    private String seatPreference; 
    
    public FlightBooking(String origin, String destination, Date departureDate,
            boolean hasInsurance, int extraBaggageWeight,
            String inFlightMeal, String seatPreference) {
			this.origin = origin;
			this.destination = destination;
			this.departureDate = departureDate;
			this.hasInsurance = hasInsurance;
			this.extraBaggageWeight = extraBaggageWeight;
			this.inFlightMeal = inFlightMeal;
			this.seatPreference = seatPreference;
    		}

@Override
	public String toString() {
		return "Naive FlightBooking Details:\n" + "Origin: " + origin + ", Destination: " + destination + "\n" + "Has Insurance: " + hasInsurance + ", Extra Baggage: " + extraBaggageWeight + "kg\n" +
		  "Meal: " + inFlightMeal + ", Seat: " + seatPreference;
	}
}
