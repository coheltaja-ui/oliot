import java.util.Scanner;
import data.Robot;
public class Main
{
    public static void main(String[] args)
    {
        System.out.println("\n--- Running Sensors ---");

        Robot robot1 = new Robot("Ground Robot", 20);
        Sensor sensor1 = new Sensor("LIDAR", robot1);

        robot1.activate();
        sensor1.scanEnvironment();

        Drone drone1 = new Drone("Drone ", 90);
        
        // im only supressing bcz i know what m doing.
        // havent forgotten that sc is still open or maybe i have xD
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);

        System.out.println("Do you want the PREMIUM version with Camera Sensor? (yes/no)");
        String choice = sc.nextLine().trim();
        if(choice.toLowerCase().startsWith("y")) {
            // drone1.addCameraSensor();
            System.out.println("PREMIUM.");
        } else {
            System.out.println("Standard version selected. Camera sensor disabled.");
        }

        drone1.activate();
        drone1.takeOff();
        drone1.moveForward();
        drone1.land();
    }
}