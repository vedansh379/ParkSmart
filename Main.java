import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot(10);
        Scanner keyboard = new Scanner(System.in);
        System.out.println("ParkSmart | Mall Parking Occupancy");

        while (true) {
            lot.showSummary();
            System.out.println("1. Park vehicle  2. Remove vehicle  3. Show slots  4. Quit");
            System.out.print("Choose an option: ");
            if (!keyboard.hasNextLine()) break;
            String choice = keyboard.nextLine().trim();

            if (choice.equals("1") || choice.equals("2")) {
                System.out.print("Vehicle number (example WB01AB1234): ");
                if (!keyboard.hasNextLine()) break;
                String plate = keyboard.nextLine();
                boolean entering = choice.equals("1");
                System.out.println(lot.processVehicle(plate, entering));
            } else if (choice.equals("3")) {
                lot.showSlots();
            } else if (choice.equals("4")) {
                break;
            } else {
                System.out.println("Choose a number from 1 to 4.");
            }
            System.out.println();
        }
        keyboard.close();
    }
}
