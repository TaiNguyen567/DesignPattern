package Structural.bridge.remote;

public class Remote {
    // Thay vì String, chúng ta dùng đối tượng Device
    protected Device device;

    public Remote(Device device) {
        this.device = device;
    }

    public void togglePower() {
        if (device.isEnable()) {
            device.disable();
        } else {
            device.enable();
        }
    }

    public void volumeDown() {

    }

    public void volumeUp() {

    }


}