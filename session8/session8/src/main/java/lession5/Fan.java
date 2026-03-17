package lession5;

public class Fan implements Observer {
    private String speed = "Tắt";

    public void setLow() {
        speed = "Chạy tốc độ thấp";
        System.out.println("Quạt: " + speed);
    }

    @Override
    public void update(int temp) {
        if (temp > 30) {
            speed = "Chạy tốc độ mạnh";
            System.out.println("Quạt: Nhiệt độ cao, chạy tốc độ mạnh");
        }
    }
}