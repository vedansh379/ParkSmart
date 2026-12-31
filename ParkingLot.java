import java.util.Locale;

public class ParkingLot {
    // Each index represents one space. null means the space is free.
    private final String[] slots;
    private int occupied = 0;

    public ParkingLot(int capacity) {
        slots = new String[capacity];
    }

    private int find(String plate) {
        for (int i = 0; i < slots.length; i++) {
            if (plate.equals(slots[i])) {
                return i;
            }
        }
        return -1;
    }

    public String processVehicle(String input, boolean entering) {
        String plate = input.trim().toUpperCase(Locale.ROOT);
        if (!plate.matches("[A-Z0-9]+")) {
            return "Use letters and digits only, without spaces.";
        }

        int index = find(plate);
        if (entering) {
            if (index != -1) {
                return "Already parked in slot " + (index + 1);
            }
            return park(plate);
        }

        if (index == -1) {
            return "Vehicle not found.";
        }
        slots[index] = null;
        occupied--;
        return "Freed slot " + (index + 1);
    }

    private String park(String plate) {
        // First-fit allocation starts at the lowest slot number.
        for (int i = 0; i < slots.length; i++) {
            if (slots[i] == null) {
                slots[i] = plate;
                occupied++;
                return "Parked in slot " + (i + 1);
            }
        }
        return "Parking is full.";
    }

    public void showSlots() {
        for (int i = 0; i < slots.length; i++) {
            String label = slots[i] == null ? "Free" : slots[i];
            System.out.println("Slot " + (i + 1) + " | " + label);
        }
    }

    public void showSummary() {
        int free = slots.length - occupied;
        double percent = 100.0 * occupied / slots.length;
        System.out.printf("Occupied %d/%d | Free %d | Occupancy %.1f%%%n",
                occupied, slots.length, free, percent);
    }
}
