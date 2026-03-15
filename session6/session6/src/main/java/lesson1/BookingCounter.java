package lesson1;

import java.util.Random;

public class BookingCounter implements Runnable {
    String counterName;
    TicketPool roomA;
    TicketPool roomB;
    int soldCount;

    public BookingCounter(String counterName, TicketPool roomB, TicketPool roomA) {
        this.counterName = counterName;
        this.roomB = roomB;
        this.roomA = roomA;
    }

    @Override
    public void run() {
        Random random = new Random();
        while (true){
            if(roomA.remainingTickets()==0 && roomB.remainingTickets()==0){
                break;
            }
            Ticket ticket=null;
            if (random.nextBoolean()){
                ticket = roomA.sellTicket();

            }else{
                ticket = roomB.sellTicket();

            }

            if (ticket!=null){
                soldCount++;
                System.out.println(counterName + " da ban ve "+ticket.ticketId);
            }
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }
    }
}
