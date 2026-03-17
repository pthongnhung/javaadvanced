package lession5;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        // thiết bị
        Light light = new Light();
        Fan fan = new Fan();
        AirConditioner ac = new AirConditioner();

        // sensor
        TemperatureSensor sensor = new TemperatureSensor();
        sensor.attach(fan);
        sensor.attach(ac);

        // commands
        Command lightOff = new LightOffCommand(light);
        Command acSet = new ACSetCommand(ac);
        Command fanLow = new FanLowCommand(fan);

        Command sleepMode = new SleepModeCommand(
                Arrays.asList(lightOff, acSet, fanLow)
        );

        // ===== 1. Kích hoạt sleep =====
        System.out.println("1. Kích hoạt chế độ ngủ");
        sleepMode.execute();

        // ===== 2. Nhiệt độ tăng =====
        System.out.println("\n2. Nhiệt độ tăng lên 32°C (giả lập)");
        sensor.setTemperature(32);
    }
}