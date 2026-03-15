package lession6;


import java.util.*;

class TicketPool {

    String roomName;
    List<Ticket> tickets = new ArrayList<>();

    int counter = 0;

    public TicketPool(String roomName, int total) {

        this.roomName = roomName;

        addTickets(total);
    }

    // tạo vé
    public synchronized void addTickets(int count) {

        for (int i = 0; i < count; i++) {

            counter++;

            String id = roomName + "-" + String.format("%03d", counter);

            tickets.add(new Ticket(id, roomName));
        }
    }

    // giữ vé
    public synchronized Ticket holdTicket(boolean isVIP) {

        for (Ticket t : tickets) {

            if (!t.isSold && !t.isHeld) {

                t.isHeld = true;
                t.isVIP = isVIP;

                // giữ trong 5 giây
                t.holdExpiryTime = System.currentTimeMillis() + 5000;

                return t;
            }
        }

        return null;
    }

    // thanh toán vé đang giữ
    public synchronized boolean sellHeldTicket(Ticket t) {

        if (t != null && t.isHeld && !t.isSold) {

            t.isHeld = false;
            t.isSold = true;

            return true;
        }

        return false;
    }

    // trả lại vé hết hạn giữ
    public synchronized void releaseExpiredTickets() {

        long now = System.currentTimeMillis();

        for (Ticket t : tickets) {

            if (t.isHeld && now > t.holdExpiryTime) {

                t.isHeld = false;

                System.out.println(
                        "TimeoutManager: Vé "
                                + t.ticketId +
                                " hết hạn giữ, đã trả lại kho");
            }
        }
    }
}
