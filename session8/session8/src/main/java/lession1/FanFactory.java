package lession1;

class FanFactory extends DeviceFactory {

    public Device createDevice() {
        return new Fan();
    }
}
