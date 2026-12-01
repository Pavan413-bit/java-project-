import java.io.*;
import java.util.*;

// One fuel entry (one visit to the petrol pump)
class FuelEntry {
    String date;
    double odometer;      // km shown on the meter
    double liters;        // fuel filled
    double pricePerLiter;

    FuelEntry(String date, double odometer, double liters, double pricePerLiter) {
        this.date = date;
        this.odometer = odometer;
        this.liters = liters;
        this.pricePerLiter = pricePerLiter;
    }

    double getTotalCost() {
        return liters * pricePerLiter;
    }
}

public class VehicleFuelLog {

    static ArrayList<FuelEntry> entries = new ArrayList<FuelEntry>();
    static Scanner sc = new Scanner(System.in);
    static final String FILE_NAME = "fuel_log.txt";

    public static void main(String[] args) {
        loadFromFile();

        int choice = 0;
        while (choice != 6) {
            showMenu();
            choice = readInt("Enter your choice: ");

            if (choice == 1) {
                addEntry();
            } else if (choice == 2) {
                viewAllEntries();
            } else if (choice == 3) {
                showSummary();
            } else if (choice == 4) {
                deleteLastEntry();
            } else if (choice == 5) {
                saveToFile();
                System.out.println("Saved to " + FILE_NAME);
            } else if (choice == 6) {
                saveToFile();
                System.out.println("Data saved. Goodbye!");
            } else {
                System.out.println("Invalid choice, try again.");
            }
        }
    }

    static void showMenu() {
        System.out.println();
        System.out.println("===== VEHICLE FUEL LOG =====");
        System.out.println("1. Add fuel entry");
        System.out.println("2. View all entries");
        System.out.println("3. Show summary");
        System.out.println("4. Delete last entry");
        System.out.println("5. Save data");
        System.out.println("6. Exit");
    }

    // ---------- main features ----------

    static void addEntry() {
        System.out.print("Enter date (dd-mm-yyyy): ");
        String date = sc.nextLine();

        double odometer = readDouble("Enter odometer reading (km): ");

        // odometer should not go backwards
        if (entries.size() > 0) {
            FuelEntry last = entries.get(entries.size() - 1);
            if (odometer <= last.odometer) {
                System.out.println("Odometer must be more than the last reading (" + last.odometer + " km).");
                return;
            }
        }

        double liters = readDouble("Enter fuel filled (liters): ");
        double price = readDouble("Enter price per liter: ");

        if (liters <= 0 || price <= 0) {
            System.out.println("Liters and price must be more than 0.");
            return;
        }

        FuelEntry e = new FuelEntry(date, odometer, liters, price);
        entries.add(e);
        System.out.println("Entry added.");
    }

    static void viewAllEntries() {
        if (entries.size() == 0) {
            System.out.println("No entries yet.");
            return;
        }

        System.out.println();
        System.out.println("No.  Date          Odometer   Liters   Price/L   Total Cost   Mileage(km/l)");
        System.out.println("------------------------------------------------------------------------------");

        for (int i = 0; i < entries.size(); i++) {
            FuelEntry e = entries.get(i);
            String mileageText = "-";

            // mileage = distance since last fill / liters filled now
            if (i > 0) {
                FuelEntry previous = entries.get(i - 1);
                double distance = e.odometer - previous.odometer;
                double mileage = distance / e.liters;
                mileageText = String.format("%.2f", mileage);
            }

            System.out.printf("%-4d %-13s %-10.1f %-8.2f %-9.2f %-12.2f %s\n",
                    (i + 1), e.date, e.odometer, e.liters, e.pricePerLiter, e.getTotalCost(), mileageText);
        }
    }

    static void showSummary() {
        if (entries.size() == 0) {
            System.out.println("No entries yet.");
            return;
        }

        double totalLiters = 0;
        double totalCost = 0;

        for (int i = 0; i < entries.size(); i++) {
            totalLiters = totalLiters + entries.get(i).liters;
            totalCost = totalCost + entries.get(i).getTotalCost();
        }

        System.out.println();
        System.out.println("----- SUMMARY -----");
        System.out.println("Total entries : " + entries.size());
        System.out.printf("Total fuel    : %.2f liters\n", totalLiters);
        System.out.printf("Total cost    : %.2f\n", totalCost);

        if (entries.size() < 2) {
            System.out.println("Add at least 2 entries to see mileage.");
            return;
        }

        FuelEntry first = entries.get(0);
        FuelEntry last = entries.get(entries.size() - 1);
        double totalDistance = last.odometer - first.odometer;

        // fuel from the first fill is not counted because it was used before the first reading
        double litersUsed = totalLiters - first.liters;
        double averageMileage = totalDistance / litersUsed;
        double costPerKm = (totalCost - first.getTotalCost()) / totalDistance;

        System.out.printf("Distance      : %.1f km\n", totalDistance);
        System.out.printf("Avg mileage   : %.2f km/l\n", averageMileage);
        System.out.printf("Cost per km   : %.2f\n", costPerKm);

        // best and worst mileage
        double best = 0;
        double worst = 1000000;
        for (int i = 1; i < entries.size(); i++) {
            double distance = entries.get(i).odometer - entries.get(i - 1).odometer;
            double mileage = distance / entries.get(i).liters;
            if (mileage > best) {
                best = mileage;
            }
            if (mileage < worst) {
                worst = mileage;
            }
        }
        System.out.printf("Best mileage  : %.2f km/l\n", best);
        System.out.printf("Worst mileage : %.2f km/l\n", worst);
    }

    static void deleteLastEntry() {
        if (entries.size() == 0) {
            System.out.println("Nothing to delete.");
            return;
        }

        System.out.print("Delete the last entry? (y/n): ");
        String answer = sc.nextLine();

        if (answer.equalsIgnoreCase("y")) {
            entries.remove(entries.size() - 1);
            System.out.println("Last entry deleted.");
        } else {
            System.out.println("Cancelled.");
        }
    }

    // ---------- file handling ----------

    static void saveToFile() {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME));
            for (int i = 0; i < entries.size(); i++) {
                FuelEntry e = entries.get(i);
                writer.println(e.date + "," + e.odometer + "," + e.liters + "," + e.pricePerLiter);
            }
            writer.close();
        } catch (IOException ex) {
            System.out.println("Could not save file.");
        }
    }

    static void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return; // first run, nothing to load
        }

        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line = reader.readLine();
            while (line != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String date = parts[0];
                    double odometer = Double.parseDouble(parts[1]);
                    double liters = Double.parseDouble(parts[2]);
                    double price = Double.parseDouble(parts[3]);
                    entries.add(new FuelEntry(date, odometer, liters, price));
                }
                line = reader.readLine();
            }
            reader.close();
            System.out.println(entries.size() + " entries loaded from file.");
        } catch (Exception ex) {
            System.out.println("Could not read the saved file.");
        }
    }

    // ---------- input helpers (so program does not crash on wrong input) ----------

    static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String text = sc.nextLine();
            try {
                return Integer.parseInt(text.trim());
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    static double readDouble(String message) {
        while (true) {
            System.out.print(message);
            String text = sc.nextLine();
            try {
                return Double.parseDouble(text.trim());
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
