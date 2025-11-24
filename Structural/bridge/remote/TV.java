package Structural.bridge.remote;

public class TV implements Device {
   int volume = 0;
   boolean enable = false;

    @Override
    public boolean isEnable() {
        return enable;
    }

    @Override
    public void enable() {
        enable = true;
    }

    @Override
    public void disable() {
        enable = false;
    }

    @Override
    public int getVolume() {
        return volume;
    }

    @Override
    public void setVolume(int percent) {
        volume = percent;
    }
}