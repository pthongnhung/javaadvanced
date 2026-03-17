package lession4;

public class Fan implements Observer {

    @Override
    public void update(int temp) {
        if (temp < 20) {
            System.out.println("Quạt: Nhiệt độ thấp, tự động TẮT");
        } else if (temp <= 25) {
            System.out.println("Quạt: Nhiệt độ vừa, chạy trung bình");
        } else {
            System.out.println("Quạt: Nhiệt độ cao, chạy tốc độ mạnh");
        }
    }
}
