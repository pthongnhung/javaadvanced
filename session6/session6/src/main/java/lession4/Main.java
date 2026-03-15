package lession4;


import java.util.function.Supplier;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        TicketPool pool = new TicketPool("A", 5);

        BookingCounter c1 = new BookingCounter("Quầy 1", pool);
        BookingCounter c2 = new BookingCounter("Quầy 2", pool);


        Thread t1 = new Thread(c1);
        Thread t2 = new Thread(c2);

        t1.start();
        t2.start();

        Thread supplier = new Thread(new Runnable() {

            @Override
            public void run() {

                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                pool.addTickets("A", 3);
            }

        });

        supplier.start();
    }
}