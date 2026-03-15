package lession2;

public class TicketSupplier implements Runnable {
    TicketPool roomA;
    TicketPool roomB;

    int supplyCount;
    int interval;
    int rounds;

    public TicketSupplier(TicketPool roomA,TicketPool roomB, int rounds,  int supplyCount, int interval) {
        this.roomA = roomA;
        this.rounds = rounds;
        this.roomB = roomB;
        this.supplyCount = supplyCount;
        this.interval = interval;
    }

    @Override
    public void run() {
        for (int i=0;i<rounds;i++){
            try {
                Thread.sleep(interval);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            roomA.addTickets(supplyCount);
            System.out.println("Nhà cung cấp: Đã thêm "+supplyCount+" vé vào phòng A");

            roomB.addTickets(supplyCount);
            System.out.println("Nhà cung cấp: Đã thêm "+supplyCount+" vé vào phòng B");
        }
    }
}
