public class Light extends SmartDevice {
    private int brightnessLevel;

    public Light(String deviceName) {
        super(deviceName);
        brightnessLevel = 50;
    }

    @Override
    public void changeSetting(int value) {
        if (value < 0 || value > 100) {
            throw new IllegalArgumentException(
                "Brightness must be between 0 and 100."
            );
        }
        brightnessLevel = value;
        System.out.println("Brightness updated to " + value + "%.");
    }

    @Override
    public void displayStatus() {
        System.out.println(
            getDeviceName() + " | Power: " +
            (isPoweredOn() ? "ON" : "OFF") +
            " | Brightness: " + brightnessLevel + "%"
        );
    }
}
