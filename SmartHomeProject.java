import java.util.ArrayList;
import java.util.Scanner;
final class SecuritySystem {
    void arm() {
        System.out.println("Security system armed");
    }
}

abstract class Device {
    private String name;

    Device(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    static void category() {
        System.out.println("Category: Home Device");
    }
    final void powerInfo() {
        System.out.println("Power: 220V");
    }
    public abstract void performAction();
}

class Lamp extends Device {
    private int brightness;

    Lamp(String name, int brightness) {
        super(name);
        this.brightness = brightness;
    }
    public void performAction() {
        System.out.println(getName() + " lamp is on. Brightness: " + brightness + "%");
    }
}

class Fan extends Device {
    Fan(String name) {
        super(name);
    }
    public void performAction() {
        System.out.println(getName() + " fan is spinning!");
    }
}

class SmartFridge extends Device {
    SmartFridge(String name) {
        super(name);
    }
    public void performAction() {
        System.out.println(getName() + " fridge is running!");
    }
}

public class SmartHomeProject {
    public static void main(String[] args) {
        ArrayList<Device> devices = new ArrayList<Device>();
        Scanner input = new Scanner(System.in);
        int choice = 0;

        while (choice != 4) {
            System.out.println("\n1. Add Lamp");
            System.out.println("2. Add Fridge");
            System.out.println("3. Run All Devices");
            System.out.println("4. Exit");
            System.out.print("Choice: ");

            try {
                choice = input.nextInt();

                if (choice == 1) {
                    System.out.print("Lamp name: ");
                    String name = input.next();
                    devices.add(new Lamp(name, 80));
                    System.out.println("Lamp added!");

                } else if (choice == 2) {
                    System.out.print("Fridge name: ");
                    String name = input.next();
                    devices.add(new SmartFridge(name));
                    System.out.println("Fridge added!");

                } else if (choice == 3) {
                    for (Device d : devices) {
                        d.performAction();
                    }
                    SecuritySystem alarm = new SecuritySystem();
                    alarm.arm();
                }

            } catch (Exception e) {
                System.out.println("Please enter a number!");
                input.next();
            }
        }

        System.out.println("Bye!");
        input.close();
    }
}