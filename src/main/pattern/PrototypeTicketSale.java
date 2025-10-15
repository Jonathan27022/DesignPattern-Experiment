package main.pattern;

public class PrototypeTicketSale implements Cloneable {
	public PrototypeTicketSale() {
		try {
			Thread.sleep(1);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	@Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
