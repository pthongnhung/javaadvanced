package lession1;
class AirConditionerFactory extends DeviceFactory {

    public Device createDevice() {
        return new AirConditioner();
    }
}
