package lession5;

import java.util.*;

class Statistics {

    public static void print(List<TicketPool> rooms) {

        System.out.println("\n=== THỐNG KÊ HIỆN TẠI ===");

        int revenue = 0;

        for (TicketPool r : rooms) {

            int sold = r.soldTickets();
            int total = r.totalTickets();

            System.out.println("Phòng " + r.roomName +
                    ": Đã bán " + sold + "/" + total + " vé");

            revenue += sold * 75000;
        }

        System.out.println("Tổng doanh thu: " + revenue + " VNĐ");
    }
}