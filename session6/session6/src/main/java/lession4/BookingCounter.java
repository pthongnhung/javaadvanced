package lession4;

public class BookingCounter implements Runnable {

    private TicketPool pool;
    private String counterName;

    public BookingCounter(String counterName, TicketPool pool) {
        this.counterName = counterName;
        this.pool = pool;
    }

    public void run() {

        while (true) {

            pool.sellTicket(counterName);

            try {
                Thread.sleep(500);
            } catch (Exception e) {
            }

        }

    }
}