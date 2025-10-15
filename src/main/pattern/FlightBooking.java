package main.pattern;

import java.util.Date;

public class FlightBooking {
    private final String origin;
    private final String destination;
    private final Date departureDate;
    private final boolean hasInsurance;
    private final int extraBaggageWeight;
    private final String inFlightMeal;
    private final String seatPreference;

    private FlightBooking(Builder builder) {
        this.origin = builder.origin;
        this.destination = builder.destination;
        this.departureDate = builder.departureDate;
        this.hasInsurance = builder.hasInsurance;
        this.extraBaggageWeight = builder.extraBaggageWeight;
        this.inFlightMeal = builder.inFlightMeal;
        this.seatPreference = builder.seatPreference;
    }

    @Override
    public String toString() {
         return "Pattern FlightBooking Details:\n" +
               "Origin: " + origin + ", Destination: " + destination + "\n" +
               "Has Insurance: " + hasInsurance + ", Extra Baggage: " + extraBaggageWeight + "kg\n" +
               "Meal: " + inFlightMeal + ", Seat: " + seatPreference;
    }

    public static class Builder {
        private final String origin;
        private final String destination;
        private final Date departureDate;
        private boolean hasInsurance = false;
        private int extraBaggageWeight = 0;
        private String inFlightMeal = "No Meal";
        private String seatPreference = "Any";

        public Builder(String origin, String destination, Date departureDate) {
            this.origin = origin;
            this.destination = destination;
            this.departureDate = departureDate;
        }

        public Builder withInsurance(boolean hasInsurance) {
            this.hasInsurance = hasInsurance;
            return this;
        }

        public Builder withExtraBaggage(int weight) {
            this.extraBaggageWeight = weight;
            return this;
        }

        public Builder withInFlightMeal(String meal) {
            this.inFlightMeal = meal;
            return this;
        }

        public Builder withSeatPreference(String seat) {
            this.seatPreference = seat;
            return this;
        }

        public FlightBooking build() {
            return new FlightBooking(this);
        }
    }
}