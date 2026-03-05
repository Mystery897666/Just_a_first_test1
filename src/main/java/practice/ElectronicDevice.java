package practice;

public class ElectronicDevice {
    private boolean isOn;

    public void turOn() {
        isOn = true;
    }

    public void turnOff() {
        isOn = false;
    }

    public boolean getDeviceStatus() {
        return isOn;
    }
}
