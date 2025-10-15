package main.common;

public class BusinessTicket implements Ticket {
    @Override
    public void showTicketDetails() {
        System.out.println("-> Business Class Flight Ticket");
    }
}