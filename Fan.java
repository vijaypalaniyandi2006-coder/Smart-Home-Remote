public class Fan extends SmartDevice {
    private int fanSpeed;

    public Fan(String deviceName) {
        super(deviceName);
        fanSpeed = 1;
    }

    @Override
    public void changeSetting(int value) {
        if (value < 1 || value > 5) {
            throw new IllegalArgumentException(
                "Fan speed must be between 1 and 5."
            );
        }
        fanSpeed = value;
        System.out.println("Fan speed updated to " + value + ".");
    }

    @Override
    public void displayStatus() {
        System.out.println(
            getDeviceName() + " | Power: " +
            (isPoweredOn() ? "ON" : "OFF") +
            " | Fan Speed: " + fanSpeed
        );
    }
}
