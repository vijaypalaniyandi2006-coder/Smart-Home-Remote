import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        SmartRemote<SmartDevice> remote = new SmartRemote<>();
        remote.addDevice(new Light("Living Room Light"));
        remote.addDevice(new Fan("Bedroom Fan"));
        remote.addDevice(new AirConditioner("Hall AC"));

        boolean running = true;

        while (running) {
            try {
                System.out.println("\\n===== SMART HOME REMOTE =====");
                System.out.println("1. Turn ON Device");
                System.out.println("2. Turn OFF Device");
                System.out.println("3. Change Device Setting");
                System.out.println("4. Display All Device Status");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");

                int choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                    case 2:
                    case 3:
                        remote.displayAllDevices();
                        System.out.print("Select device number: ");
                        int deviceNumber = scanner.nextInt();
                        int index = deviceNumber - 1;

                        if (choice == 1) {
                            remote.turnOnDevice(index);
                        } else if (choice == 2) {
                            remote.turnOffDevice(index);
                        } else {
                            System.out.println("Light: brightness (0-100)");
                            System.out.println("Fan: speed (1-5)");
                            System.out.println("AC: temperature (16-30)");
                            System.out.print("Enter new setting: ");
                            int value = scanner.nextInt();
                            remote.changeDeviceSetting(index, value);
                        }
                        break;

                    case 4:
                        remote.displayAllDevices();
                        break;

                    case 5:
                        running = false;
                        System.out.println(
                            "Thank you for using Smart Home Remote!"
                        );
                        break;

                    default:
                        System.out.println(
                            "Invalid choice. Please select 1 to 5."
                        );
                }
            } catch (InputMismatchException exception) {
                System.out.println("Error: Please enter a valid number.");
                scanner.nextLine();
            } catch (IllegalArgumentException |
                     IndexOutOfBoundsException exception) {
                System.out.println("Error: " + exception.getMessage());
            }
        }

        scanner.close();
    }
}
