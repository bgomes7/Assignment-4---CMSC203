/*
 * Class: CMSC203 CRN 23011
 * Instructor: Huseyin Aygun
 * Description: Property Management
 * Due: 10/26/2026
 * Platform/compiler: Windows 11, Eclipse IDE, Java JDK
 * I pledge that I have completed the programming assignment independently. 
 * I have not copied the code from a student or any source. 
 * I have not given my code to any student.
 * Print your Name here: Brian Gomes
 */

import java.util.Locale;
import java.util.Scanner;

/**
 * Console driver. Shows a menu that adds properties to a ManagementCompany,
 * lists them, and shows the total rent.
 *
 * @author Brian Gomes
 */
public class PropertyDriver {

    /** Company name used by the program. */
    public static final String COMPANY_NAME = "Campus Realty";

    /** Company tax ID used by the program. */
    public static final String COMPANY_TAX_ID = "123-45-6789";

    private static final String BANNER = "====================================";

    /**
     * Creates the management company the program works with.
     *
     * @return a new, empty ManagementCompany
     */
    public static ManagementCompany createCompany() {
        return new ManagementCompany(COMPANY_NAME, COMPANY_TAX_ID);
    }

    /**
     * Builds the menu text that is shown before each choice.
     *
     * @return the menu
     */
    public static String getMenu() {
        return BANNER + "\n"
             + "Assignment 4: Property Manager\n"
             + BANNER + "\n"
             + "1 - Add Property\n"
             + "2 - Display All Properties\n"
             + "3 - Show Total Rent\n"
             + "4 - Exit";
    }

    /**
     * Tries to add a property from text the user typed. The rent must be a
     * number that is 0 or more.
     *
     * @param company  the company to add to
     * @param name     the property name
     * @param city     the city
     * @param rentText the rent as typed
     * @param owner    the owner's name
     * @return a message saying where the property was added, or why not
     */
    public static String addProperty(ManagementCompany company, String name,
                                     String city, String rentText, String owner) {
        double rent;
        try {
            rent = Double.parseDouble(rentText.trim());
        } catch (NumberFormatException ex) {
            return "Invalid rent. Please enter a number.";
        }
        if (rent < 0) {
            return "Invalid rent. Rent cannot be negative.";
        }
        int index = company.addProperty(new Property(name, city, rent, owner));
        if (index == ManagementCompany.ERROR_CODE) {
            return "Cannot add property. The company already has "
                    + ManagementCompany.MAX_PROPERTIES + " properties.";
        }
        return "Property added at index " + index + ".";
    }

    /**
     * Builds the total rent line for menu choice 3.
     *
     * @param company the company
     * @return the total rent message
     */
    public static String getTotalRentMessage(ManagementCompany company) {
        return String.format(Locale.US, "Total rent: $%.2f", company.totalRent());
    }

    /**
     * Runs the menu until the user picks 4 (Exit) or the input ends.
     *
     * @param input   where the user's typing is read from
     * @param company the company to work with
     */
    public static void run(Scanner input, ManagementCompany company) {
        boolean running = true;
        while (running) {
            System.out.println(getMenu());
            System.out.print("Enter choice (1-4): ");
            if (!input.hasNextLine()) {
                break;
            }
            String choice = input.nextLine().trim();

            switch (choice) {
                case "1":
                    if (company.isFull()) {
                        System.out.println("Cannot add property. The company already has "
                                + ManagementCompany.MAX_PROPERTIES + " properties.");
                        break;
                    }
                    String name = prompt(input, "Enter property name: ");
                    String city = prompt(input, "Enter city: ");
                    String rent = prompt(input, "Enter monthly rent: ");
                    String owner = prompt(input, "Enter owner name: ");
                    System.out.println(addProperty(company, name, city, rent, owner));
                    break;
                case "2":
                    System.out.println(company);
                    break;
                case "3":
                    System.out.println(getTotalRentMessage(company));
                    break;
                case "4":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number from 1 to 4.");
            }
            System.out.println();
        }
        showBackup(company);
    }

    /**
     * Program entry point. Creates the company, runs the menu, and prints
     * the programmer's name at the end.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            run(input, createCompany());
        }
        System.out.println("Programmer: Brian Gomes");
    }

    // Shows a message and returns the line the user typed.
    private static String prompt(Scanner input, String message) {
        System.out.print(message);
        return input.hasNextLine() ? input.nextLine().trim() : "";
    }

    // Uses the ManagementCompany copy constructor to make a backup and shows
    // that it matches the original before the program ends.
    private static void showBackup(ManagementCompany company) {
        ManagementCompany backup = new ManagementCompany(company);
        System.out.printf(Locale.US,
                "Backup made with the copy constructor. Properties: %d, Total rent: $%.2f%n",
                backup.getPropertyCount(), backup.totalRent());
    }
}
