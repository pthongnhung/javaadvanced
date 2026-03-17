package lession3;

public class Main {
    public static void main(String[] args) {

        // thiết bị
        Light light = new Light();
        Fan fan = new Fan();
        AirConditioner ac = new AirConditioner();

        // command
        Command lightOn = new LightOnCommand(light);
        Command lightOff = new LightOffCommand(light);
        Command fanOn = new FanOnCommand(fan);
        Command acSet = new ACSetTemperatureCommand(ac, 20);

        // remote
        RemoteControl remote = new RemoteControl();

        // sử dụng
        remote.pressButton(lightOn);
        remote.pressButton(fanOn);
        remote.pressButton(acSet);

        // undo
        remote.pressUndo();
        remote.pressUndo();
        remote.pressUndo();
    }
}