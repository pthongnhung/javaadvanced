package lession2;

class AirConditioner {
    void off() {
        System.out.println("FACADE: Tắt điều hòa");
    }

    void setTemperature(int temp) {
        System.out.println("FACADE: Điều hòa set " + temp + "°C");
    }
}
