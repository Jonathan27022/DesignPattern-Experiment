package main.runner;

public class PerformanceTest {
	
	public static void memoryMeasurement(Runnable task, String taskName) {
		System.gc();
		try { Thread.sleep(1000); } catch (InterruptedException e) {}
		
		long memoryBefore = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();	
		task.run();
		long memoryAfter = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
		
		System.out.printf("Memory for '%s': %.2f MB%n", taskName, (double) (memoryAfter - memoryBefore) / (1024 * 1024));
		
		
	}
	
	public static void measureTime(Runnable task, String taskName) {
		long startTime = System.nanoTime();
		task.run();
		long endTime = System.nanoTime();
		
		System.out.printf("Time for '%s': %.2f ms%n", taskName, (double) (endTime - startTime) / 1_000_000);
	}
}
