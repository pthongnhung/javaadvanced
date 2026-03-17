package lession2;

public class SmartHomeFacade {
    Light light= new Light();
    Fan fan = new Fan();
    AirConditioner airConditioner = new AirConditioner();

    TemperatureSensor sensor;

    public SmartHomeFacade(TemperatureSensor sensor) {
        this.sensor = sensor;
    }

    public void leaveHome(){
        light.off();
        fan.off();
        airConditioner.off();
    }
    public void sleepMode(){
        light.off();
        airConditioner.setTemperature(28);
        fan.lowSpeed();
    }

    public void getCurrentTemperature(){
        double temp = sensor.getTemperatureCelsius();
        System.out.println("Nhiet do hien tai: "+temp+ "C");
    }
}
