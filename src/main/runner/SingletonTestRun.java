package main.runner;

import main.naive.PaymentGatewayManager;
import main.pattern.SingletonPaymentGatewayManager;

public class SingletonTestRun {
	public static void runNaiveTest() {
	    Object[] references = new Object[1_000_000];
	    for (int i = 0; i < references.length; i++) {
	        references[i] = new main.naive.PaymentGatewayManager();
	    }
	}

	public static void runPatternTest() {
	    Object[] references = new Object[1_000_000];
	    for (int i = 0; i < references.length; i++) {
	        references[i] = main.pattern.SingletonPaymentGatewayManager.getInstance();
	    }
	}
	
	public static void main(String[] args) {
		System.out.println("Singleton Pattern Experiment");
		PerformanceTest.memoryMeasurement(SingletonTestRun::runNaiveTest, "Singleton Naive");
		PerformanceTest.memoryMeasurement(SingletonTestRun::runPatternTest, "Singleton Pattern");
	}
}
