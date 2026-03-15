package lession6;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        List<TicketPool> pools = new ArrayList<>();

        // 3 phòng chiếu
        pools.add(new TicketPool("A", 5));
        pools.add(new TicketPool("B", 6));
        pools.add(new TicketPool("C", 4));

        // 5 quầy bán vé
        for (int i = 1; i <= 5; i++) {

            new Thread(
                    new BookingCounter("Quầy " + i, pools)
            ).start();
        }

        // thread quản lý timeout
        new Thread(new TimeoutManager(pools)).start();
    }
}