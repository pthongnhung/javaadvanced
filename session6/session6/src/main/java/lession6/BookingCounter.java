package lession6;

import java.util.*;

class BookingCounter implements Runnable {

    String name;

    List<TicketPool> pools;

    Random random = new Random();

    public BookingCounter(String name, List<TicketPool> pools) {

        this.name = name;
        this.pools = pools;
    }

    @Override
    public void run() {

        while (true) {

            try {

                // chọn phòng ngẫu nhiên
                TicketPool pool = pools.get(random.nextInt(pools.size()));

                boolean isVIP = random.nextBoolean();

                Ticket ticket = pool.holdTicket(isVIP);

                if (ticket == null) {

                    System.out.println(name +
                            ": Không còn vé phòng " +
                            pool.roomName);

                    Thread.sleep(1000);

                    continue;
                }

                System.out.println(name +
                        ": Đã giữ vé " +
                        ticket.ticketId +
                        (isVIP ? " (VIP)" : "") +
                        ". Vui lòng thanh toán trong 5s");

                // khách suy nghĩ
                Thread.sleep(3000);

                boolean success = pool.sellHeldTicket(ticket);

                if (success) {

                    System.out.println(name +
                            ": Thanh toán thành công vé " +
                            ticket.ticketId);
                }

            } catch (Exception e) {

                e.printStackTrace();
            }
        }
    }
}