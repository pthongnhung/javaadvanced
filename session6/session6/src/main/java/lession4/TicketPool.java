package lession4;

import java.util.ArrayList;
import java.util.List;

public class TicketPool {

    private List<Ticket> tickets = new ArrayList<>();

    public TicketPool(String roomName, int totalTickets) {
        for (int i = 1; i <= totalTickets; i++) {
            String id = roomName + "-" + String.format("%03d", i);
            tickets.add(new Ticket(id, roomName));
        }
    }

    // bán vé
    public synchronized Ticket sellTicket(String counterName) {

        while (true) {

            for (Ticket t : tickets) {

                if (!t.isSold) {
                    t.isSold = true;
                    System.out.println(counterName + " bán vé " + t.ticketId);
                    return t;
                }

            }

            try {
                System.out.println(counterName + ": Hết vé, đang chờ...");
                wait(); // chờ khi hết vé
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    // thêm vé mới
    public synchronized void addTickets(String roomName, int number) {

        int start = tickets.size() + 1;

        for (int i = 0; i < number; i++) {

            String id = roomName + "-" + String.format("%03d", start + i);
            tickets.add(new Ticket(id, roomName));

        }

        System.out.println("Nhà cung cấp: Đã thêm " + number + " vé vào phòng " + roomName);

        notifyAll(); // đánh thức các quầy
    }
}
