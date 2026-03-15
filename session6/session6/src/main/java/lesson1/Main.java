package lesson1;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        TicketPool roomA = new TicketPool("A",10);
        TicketPool roomB = new TicketPool("B",10);

        BookingCounter counter1 = new BookingCounter("Quay 1",roomA,roomB);
        BookingCounter counter2 = new BookingCounter("Quay 2",roomA,roomB);

        Thread t1= new Thread(counter1);
        Thread t2 = new Thread(counter2);

        t1.start();;
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Quầy 1 bán được: " + counter1.soldCount);
        System.out.println("Quầy 2 bán được: " + counter2.soldCount);

        System.out.println("Vé còn lại phòng A: " + roomA.remainingTickets());
        System.out.println("Vé còn lại phòng B: " + roomB.remainingTickets());
    }
}
