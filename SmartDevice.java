public abstract class SmartDevice {
    private final String deviceName;
    private boolean poweredOn;

    public SmartDevice(String deviceName) {
        this.deviceName = deviceName;
        this.poweredOn = false;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public boolean isPoweredOn() {
        return poweredOn;
    }

    public void turnOn() {
        poweredOn = true;
        System.out.println(deviceName + " turned ON.");
    }

    public void turnOff() {
        poweredOn = false;
        System.out.println(deviceName + " turned OFF.");
    }

    public abstract void changeSetting(int value);

    public abstract void displayStatus();
}
