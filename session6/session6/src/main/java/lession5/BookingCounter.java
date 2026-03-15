package lession5;


import java.util.*;

class BookingCounter implements Runnable {

    String counterName;
    List<TicketPool> rooms;
    volatile boolean running = true; // dùng để pause
    volatile boolean paused = false;

    public BookingCounter(String name, List<TicketPool> rooms) {

        this.counterName = name;
        this.rooms = rooms;
    }

    public void pause() {
        paused = true;
    }

    public void resume() {
        paused = false;
    }

    @Override
    public void run() {

        Random random = new Random();

        System.out.println(counterName + " bắt đầu bán vé...");

        while (running) {

            if (paused) continue; // nếu pause thì chờ

            TicketPool room = rooms.get(random.nextInt(rooms.size()));

            Ticket ticket = room.sellTicket();

            if (ticket != null) {

                System.out.println(counterName +
                        " đã bán vé " +
                        ticket.ticketId);
            }

            try {
                Thread.sleep(500);
            } catch (Exception e) {
            }
        }
    }
}