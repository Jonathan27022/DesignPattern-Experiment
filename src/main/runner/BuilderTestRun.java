package main.runner;

import java.util.Date;

public class BuilderTestRun {
    public static void main(String[] args) {
        System.out.println("Builder Pattern Experiment");
        Date today = new Date();

        System.out.println("Naive Approach");
        main.naive.FlightBooking naiveBooking = new main.naive.FlightBooking(
            "CGK", "DPS", today, true, 20, "Nasi Goreng", "Window"
        );
        System.out.println(naiveBooking);

        System.out.println("\nPattern Approach");
        main.pattern.FlightBooking patternBooking = new main.pattern.FlightBooking.Builder("CGK", "DPS", today)
            .withInsurance(true)
            .withExtraBaggage(20)
            .withInFlightMeal("Nasi Goreng")
            .withSeatPreference("Window")
            .build();
        System.out.println(patternBooking);
    }
}