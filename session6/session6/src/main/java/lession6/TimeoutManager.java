package lession6;

import java.util.*;

class TimeoutManager implements Runnable {

    List<TicketPool> pools;

    public TimeoutManager(List<TicketPool> pools) {

        this.pools = pools;
    }

    @Override
    public void run() {

        while (true) {

            try {

                Thread.sleep(1000);

                for (TicketPool p : pools) {

                    p.releaseExpiredTickets();
                }

            } catch (Exception e) {

                e.printStackTrace();
            }
        }
    }
}