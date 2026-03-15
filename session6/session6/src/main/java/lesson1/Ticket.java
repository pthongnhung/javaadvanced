package lesson1;

public class Ticket {
    String ticketId;
    String roomName;
    boolean iSold;

    public Ticket() {
    }

    public Ticket(String ticketId, String roomName) {
        this.ticketId = ticketId;
        this.roomName = roomName;
        this.iSold = false;
    }
}
