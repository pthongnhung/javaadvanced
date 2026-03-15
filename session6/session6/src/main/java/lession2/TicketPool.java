package lession2;

import java.util.ArrayList;
import java.util.List;

class TicketPool {

    String roomName;           // tên phòng
    List<Ticket> tickets;      // danh sách vé
    int ticketCounter = 0;     // đếm số vé đã tạo

    public TicketPool(String roomName, int totalTickets) {

        this.roomName = roomName;
        tickets = new ArrayList<>();

        addTickets(totalTickets); // tạo vé ban đầu
    }

    // bán vé
    public synchronized Ticket sellTicket() {

        for (Ticket t : tickets) {

            if (!t.isSold) {
                t.isSold = true;
                return t;
            }
        }

        return null;
    }

    // thêm vé mới
    public synchronized void addTickets(int count){

        for (int i = 0; i < count; i++) {

            ticketCounter++;

            String id = roomName + "-" + String.format("%03d", ticketCounter);

            tickets.add(new Ticket(id, roomName));
        }
    }

    // đếm vé còn lại
    public int remainingTickets() {

        int count = 0;

        for (Ticket t : tickets) {
            if (!t.isSold) {
                count++;
            }
        }

        return count;
    }
}