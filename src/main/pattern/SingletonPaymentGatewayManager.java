package main.pattern;

public class SingletonPaymentGatewayManager {
	private static final SingletonPaymentGatewayManager INSTANCE = new SingletonPaymentGatewayManager();
    private SingletonPaymentGatewayManager() {}
    public static SingletonPaymentGatewayManager getInstance() { return INSTANCE; }
}