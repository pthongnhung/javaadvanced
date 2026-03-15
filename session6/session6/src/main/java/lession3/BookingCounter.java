package lession3;

import lession3.Ticket;

class BookingCounter implements Runnable {

    String counterName;
    TicketPool roomA;
    TicketPool roomB;

    public BookingCounter(String counterName, TicketPool roomA, TicketPool roomB) {
        this.counterName = counterName;
        this.roomA = roomA;
        this.roomB = roomB;
    }

    // bán vé combo (1 vé A + 1 vé B)
    public void sellComboSafe(){
        TicketPool first= roomA;
        TicketPool second=roomB;

        synchronized (first){
            synchronized (second){
                Ticket ticketA = roomA.sellTicket();
                Ticket ticketB = roomB.sellTicket();

                if(ticketA==null || ticketB==null){
                    if (ticketA!=null) ticketA.isSold=false;
                    if (ticketB!=null) ticketB.isSold=false;
                    System.out.println(counterName+ "bán combo thất bại");
                    return;
                }

                System.out.println(counterName +" bán combo thành công: "+ticketA.ticketId+" & "+ticketB.ticketId);
            }

        }
    }

    @Override
    public void run() {
        while (true){
            if(roomA.remainingTickets()==0 || roomB.remainingTickets()==0){
                break;
            }
            sellComboSafe();
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

    }
}