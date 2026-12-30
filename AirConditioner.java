public class AirConditioner extends SmartDevice {
    private int temperature;

    public AirConditioner(String deviceName) {
        super(deviceName);
        temperature = 24;
    }

    @Override
    public void changeSetting(int value) {
        if (value < 16 || value > 30) {
            throw new IllegalArgumentException(
                "Temperature must be between 16 and 30."
            );
        }
        temperature = value;
        System.out.println("AC temperature updated to " + value + " C.");
    }

    @Override
    public void displayStatus() {
        System.out.println(
            getDeviceName() + " | Power: " +
            (isPoweredOn() ? "ON" : "OFF") +
            " | Temperature: " + temperature + " C"
        );
    }
}
