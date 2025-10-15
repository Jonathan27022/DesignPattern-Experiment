package main.runner;

public class PrototypeTestRun {
	public static void runNaiveTest() {
        for (int i = 0; i < 100_000; i++) {
            new main.naive.TicketSale();
        }
    }
	
	public static void runPatternTest() {
        try {
            main.pattern.PrototypeTicketSale template = new main.pattern.PrototypeTicketSale();
            for (int i = 0; i < 100_000; i++) {
                template.clone();
            }
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
    }
	
	public static void main(String[] args) {
		System.out.println("Prototype Pattern Experiment");
		PerformanceTest.measureTime(PrototypeTestRun::runNaiveTest, "Prototype Naive");
		PerformanceTest.measureTime(PrototypeTestRun::runPatternTest, "Prototype Pattern");
	}
}
