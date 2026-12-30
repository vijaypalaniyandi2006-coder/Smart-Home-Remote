import java.util.ArrayList;
import java.util.List;

public class SmartRemote<T extends SmartDevice> {
    private final List<T> devices = new ArrayList<>();

    public void addDevice(T device) {
        if (device == null) {
            throw new IllegalArgumentException("Device cannot be null.");
        }
        devices.add(device);
    }

    public void turnOnDevice(int index) {
        getDevice(index).turnOn();
    }

    public void turnOffDevice(int index) {
        getDevice(index).turnOff();
    }

    public void changeDeviceSetting(int index, int value) {
        getDevice(index).changeSetting(value);
    }

    private T getDevice(int index) {
        if (index < 0 || index >= devices.size()) {
            throw new IndexOutOfBoundsException("Invalid device number.");
        }
        return devices.get(index);
    }

    public void displayAllDevices() {
        System.out.println("\\n===== DEVICE STATUS =====");
        for (int index = 0; index < devices.size(); index++) {
            System.out.print((index + 1) + ". ");
            devices.get(index).displayStatus();
        }
    }

    public int getDeviceCount() {
        return devices.size();
    }
}
