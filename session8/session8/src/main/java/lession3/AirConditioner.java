package lession3;

public class AirConditioner {
    private int temperature = 25;

    public void setTemperature(int temp) {
        System.out.println("Set temperature to " + temp);
        this.temperature = temp;
    }

    public int getTemperature() {
        return temperature;
    }
}
