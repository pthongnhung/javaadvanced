package lession5;

import java.util.ArrayList;
import java.util.List;

class TicketPool {

    String roomName;
    List<Ticket> tickets = new ArrayList<>();
    int ticketCounter = 0;

    public TicketPool(String roomName, int totalTickets) {

        this.roomName = roomName;

        addTickets(totalTickets); // tạo vé ban đầu
    }

    public synchronized Ticket sellTicket() {

        for (Ticket t : tickets) {

            if (!t.isSold) {
                t.isSold = true;
                return t;
            }
        }

        return null; // hết vé
    }

    public synchronized void addTickets(int count) {

        for (int i = 0; i < count; i++) {

            ticketCounter++;

            String id = roomName + "-" + String.format("%03d", ticketCounter);

            tickets.add(new Ticket(id, roomName));
        }
    }

    public int soldTickets() {

        int count = 0;

        for (Ticket t : tickets) {

            if (t.isSold) count++;
        }

        return count;
    }

    public int totalTickets() {

        return tickets.size();
    }
}
