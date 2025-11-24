package Structural.bridge.remote;

public class AdvancedRemote extends Remote {
    // Không cần biến currentVolume vì đã có thể lấy từ device

    public AdvancedRemote(Device device) {
        super(device);
    }

    public void mute() {
        System.out.println("Remote: mute");
        device.setVolume(0);
    }
}