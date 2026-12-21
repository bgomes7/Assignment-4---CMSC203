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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests the helper methods of PropertyDriver and runs the menu with typed
 * input to check what it prints.
 *
 * @author Brian Gomes
 */
public class PropertyDriverJUnitTestStudent {

    private ManagementCompany company;
    private final ByteArrayOutputStream captured = new ByteArrayOutputStream();
    private PrintStream originalOut;

    /** Creates a company and starts capturing System.out. */
    @BeforeEach
    public void setUp() {
        company = PropertyDriver.createCompany();
        originalOut = System.out;
        System.setOut(new PrintStream(captured));
    }

    /** Puts System.out back. */
    @AfterEach
    public void tearDown() {
        System.setOut(originalOut);
    }

    /** The company uses the name and tax ID from the assignment. */
    @Test
    public void testCreateCompany() {
        assertEquals("Campus Realty", company.getName());
        assertEquals("123-45-6789", company.getTaxId());
        assertEquals(0, company.getPropertyCount());
    }

    /** A valid property is added and the message names its index. */
    @Test
    public void testAddPropertyValid() {
        assertEquals("Property added at index 0.",
                PropertyDriver.addProperty(company, "Property-1", "Rockville", "3500", "Joe"));
        assertEquals("Property added at index 1.",
                PropertyDriver.addProperty(company, "Property-2", "Gaithersburg", "2500", "Mary"));
        assertEquals("Total rent: $6000.00", PropertyDriver.getTotalRentMessage(company));
    }

    /** Rent that is not a number, or is negative, is refused. */
    @Test
    public void testAddPropertyInvalidRent() {
        assertEquals("Invalid rent. Please enter a number.",
                PropertyDriver.addProperty(company, "Shed", "Olney", "abc", "Sam"));
        assertEquals("Invalid rent. Rent cannot be negative.",
                PropertyDriver.addProperty(company, "Shed", "Olney", "-50", "Sam"));
        assertEquals(0, company.getPropertyCount());
    }

    /** The sixth property gets the full message. */
    @Test
    public void testAddPropertyWhenFull() {
        for (int i = 0; i < ManagementCompany.MAX_PROPERTIES; i++) {
            PropertyDriver.addProperty(company, "P" + i, "Potomac", "1000", "Owner");
        }
        assertEquals("Cannot add property. The company already has 5 properties.",
                PropertyDriver.addProperty(company, "Extra", "Potomac", "1000", "Owner"));
    }

    /** Runs the menu: add one property, display, total, a bad choice, then exit. */
    @Test
    public void testRunMenu() {
        String typed = "1\nProperty-1\nRockville\n3500\nJoe\n2\n3\n9\n4\n";
        PropertyDriver.run(new Scanner(typed), company);
        String output = captured.toString();

        assertTrue(output.contains("Assignment 4: Property Manager"));
        assertTrue(output.contains("Property added at index 0."));
        assertTrue(output.contains("0: Property-1, Rockville, Rent: $3500.00, Owner: Joe"));
        assertTrue(output.contains("Total rent: $3500.00"));
        assertTrue(output.contains("Invalid choice. Please enter a number from 1 to 4."));
        assertTrue(output.contains("Backup made with the copy constructor. Properties: 1"));
    }
}
