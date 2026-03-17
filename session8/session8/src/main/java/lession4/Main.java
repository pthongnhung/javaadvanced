package lession4;

public class Main {
    public static void main(String[] args) {

        TemperatureSensor sensor = new TemperatureSensor();
        Fan fan = new Fan();
        Humidifier humidifier = new Humidifier();

        // Đăng ký
        System.out.println("Đăng ký quạt và máy tạo ẩm");
        sensor.attach(fan);
        System.out.println("Quạt: Đã đăng ký nhận thông báo");

        sensor.attach(humidifier);
        System.out.println("Máy tạo ẩm: Đã đăng ký");

        // Nhiệt độ 18
        System.out.println("\nSet nhiệt độ = 18");
        sensor.setTemperature(18);

        // Nhiệt độ 26
        System.out.println("\nSet nhiệt độ = 26");
        sensor.setTemperature(26);
    }
}