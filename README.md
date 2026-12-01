# Vehicle Fuel Log

A simple console program in Java to keep a record of the fuel you fill in your vehicle. You can add entries, see them in a table, and check your mileage and fuel cost.

**Author:** Vankina Pavan

## What it does

- Add a fuel entry (date, odometer reading, liters filled, price per liter)
- View all entries in a table with the mileage of each fill-up
- Show a summary: total fuel, total cost, distance, average mileage, cost per km, best and worst mileage
- Delete the last entry if you made a mistake
- Save data to a file and load it again when the program starts

## How to run

You need Java (JDK) installed.

1. Open the project folder in the terminal
2. Compile the program:
   ```
   javac Main.java
   ```
3. Run it:
   ```
   java Main
   ```

## How to use

When the program starts you will see this menu:

```
===== VEHICLE FUEL LOG =====
1. Add fuel entry
2. View all entries
3. Show summary
4. Delete last entry
5. Save data
6. Exit
```

Type the number of the option and press Enter.

Example entry:

```
Enter date (dd-mm-yyyy): 01-12-2026
Enter odometer reading (km): 1000
Enter fuel filled (liters): 10
Enter price per liter: 100
```

## How mileage is calculated

Mileage = distance travelled since the last fill-up / liters filled now

For example, if the odometer was 1000 km last time and is 1300 km now, and you filled 20 liters, then mileage = 300 / 20 = 15 km/l.

This works best if you fill the tank full every time. You need at least 2 entries to see mileage.

## Files

| File | Purpose |
|------|---------|
| `Main.java` | The whole program (menu, features, file handling) |
| `fuel_log.txt` | Created automatically when you save. Stores all entries |

## Program structure

- `FuelEntry` class: stores one fuel entry (date, odometer, liters, price) and gives the total cost
- `Main` class: has the menu and all the methods
  - `addEntry()`, `viewAllEntries()`, `showSummary()`, `deleteLastEntry()`
  - `saveToFile()`, `loadFromFile()`
  - `readInt()`, `readDouble()` keep the program from crashing on wrong input

Entries are kept in an `ArrayList` while the program runs, and saved to `fuel_log.txt` as one line per entry, with values separated by commas.

## Things to note

- The odometer reading must be more than the previous one
- Liters and price must be more than 0
- Delete `fuel_log.txt` if you want to start with a fresh log
