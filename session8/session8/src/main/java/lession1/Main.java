package lession1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HardwareConnection connection = null;
        Device device=null;

        while (true){

            System.out.println("1. Kết nối phần cứng");
            System.out.println("2. Tạo thiết bị");
            System.out.println("3. Bật thiết bị");
            System.out.println("4. Tắt thiết bị");
            System.out.println("0. Thoát");
            int choice = sc.nextInt();

            switch (choice){
                case 1:
                    connection = HardwareConnection.getInstance();
                    connection.connect();
                    break;
                case 2:
                    System.out.println("1. Đèn");
                    System.out.println("2. Quạt");
                    System.out.println("3. Điều hòa");

                    int type = sc.nextInt();

                    DeviceFactory factory = null;

                    if (type == 1) factory = new LightFactory();
                    else if (type == 2) factory = new FanFactory();
                    else if (type == 3) factory = new AirConditionerFactory();

                case 3:
                    if (device != null) device.turnOn();
                    else System.out.println("Chưa có thiết bị");
                    break;

                case 4:
                    if (device != null) device.turnOff();
                    else System.out.println("Chưa có thiết bị");
                    break;

                case 0:
                    return;

            }
        }
    }
}
