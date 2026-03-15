package lession5;
import java.util.*;
import java.util.concurrent.*;

public class Main {

    static List<TicketPool> rooms = new ArrayList<>();
    static List<BookingCounter> counters = new ArrayList<>();

    static ExecutorService executor;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Bắt đầu mô phỏng");
            System.out.println("2. Tạm dừng");
            System.out.println("3. Tiếp tục");
            System.out.println("4. Thêm vé vào phòng");
            System.out.println("5. Xem thống kê");
            System.out.println("6. Phát hiện deadlock");
            System.out.println("7. Thoát");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Số phòng: ");
                    int roomCount = sc.nextInt();

                    System.out.print("Số vé/phòng: ");
                    int ticketCount = sc.nextInt();

                    System.out.print("Số quầy: ");
                    int counterCount = sc.nextInt();

                    for (int i = 0; i < roomCount; i++) {

                        char name = (char) ('A' + i);

                        rooms.add(new TicketPool("" + name, ticketCount));
                    }

                    executor = Executors.newFixedThreadPool(counterCount);

                    for (int i = 1; i <= counterCount; i++) {

                        BookingCounter c =
                                new BookingCounter("Quầy " + i, rooms);

                        counters.add(c);

                        executor.execute(c);
                    }

                    System.out.println("Hệ thống đã khởi động");

                    break;

                case 2:

                    for (BookingCounter c : counters) {
                        c.pause();
                    }

                    System.out.println("Đã tạm dừng tất cả quầy.");

                    break;

                case 3:

                    for (BookingCounter c : counters) {
                        c.resume();
                    }

                    System.out.println("Đã tiếp tục hoạt động.");

                    break;

                case 4:

                    System.out.print("Chọn phòng: ");
                    String name = sc.next();

                    System.out.print("Số vé thêm: ");
                    int count = sc.nextInt();

                    for (TicketPool r : rooms) {

                        if (r.roomName.equals(name)) {

                            r.addTickets(count);
                        }
                    }

                    break;

                case 5:

                    Statistics.print(rooms);

                    break;

                case 6:

                    new DeadlockDetector().run();

                    break;

                case 7:

                    if (executor != null) executor.shutdownNow();

                    System.out.println("Đang dừng hệ thống...");
                    return;
            }
        }
    }
}