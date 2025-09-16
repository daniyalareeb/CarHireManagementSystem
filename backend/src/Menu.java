import java.util.Scanner;
// it display the menu when we run the program
public class Menu {
    public static void displayMenu() {
        System.out.println("=== Car Hire System ===");
        System.out.println("1. Add a new car");
        System.out.println("2. View all cars");
        System.out.println("3. Book a car");
        System.out.println("4. View all bookings");
        System.out.println("5. Check car availability");
        System.out.println("6. Exit");
        System.out.print("Choose an option: ");
    }
    // get the user choice from the above menu
    public static int getUserChoice() {
        Scanner input = new Scanner(System.in);
        return input.nextInt();
    }
}