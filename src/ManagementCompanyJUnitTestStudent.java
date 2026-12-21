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
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests adding properties, total rent, the full-array case, and the deep
 * copy constructor of ManagementCompany.
 *
 * @author Brian Gomes
 */
public class ManagementCompanyJUnitTestStudent {

    private ManagementCompany company;

    /** Creates an empty company before each test. */
    @BeforeEach
    public void setUp() {
        company = new ManagementCompany("Bay Homes", "987-65-4321");
    }

    /** A new company has no properties and no rent. */
    @Test
    public void testNewCompanyIsEmpty() {
        assertEquals(0, company.getPropertyCount());
        assertEquals(0.0, company.totalRent(), 0.001);
    }

    /** Properties go into index 0, 1, 2 and the rent adds up. */
    @Test
    public void testAddPropertyAndTotalRent() {
        assertEquals(0, company.addProperty(new Property("Unit A", "Bethesda", 2100.0, "Lee")));
        assertEquals(1, company.addProperty(new Property("Unit B", "Bethesda", 1950.25, "Kim")));
        assertEquals(2, company.addProperty(new Property("Unit C", "Wheaton", 1400.0, "Patel")));
        assertEquals(3, company.getPropertyCount());
        assertEquals(5450.25, company.totalRent(), 0.001);
    }

    /** The sixth property is refused with -1 and nothing changes. */
    @Test
    public void testAddPropertyWhenFull() {
        for (int i = 0; i < ManagementCompany.MAX_PROPERTIES; i++) {
            company.addProperty(new Property("House " + i, "Laurel", 1000.0, "Owner"));
        }
        assertTrue(company.isFull());
        assertEquals(-1, company.addProperty(new Property("Extra", "Laurel", 500.0, "X")));
        assertEquals(ManagementCompany.MAX_PROPERTIES, company.getPropertyCount());
        assertEquals(5000.0, company.totalRent(), 0.001);
    }

    /** A null property is refused. */
    @Test
    public void testAddNullProperty() {
        assertEquals(-1, company.addProperty(null));
        assertEquals(0, company.getPropertyCount());
    }

    /** The company stores a copy, so changing the original later has no effect. */
    @Test
    public void testAddPropertyStoresCopy() {
        Property original = new Property("Loft", "Columbia", 1700.0, "Ana");
        company.addProperty(original);
        original.setRentAmount(1.0);
        assertEquals(1700.0, company.totalRent(), 0.001);
    }

    /** The copy constructor copies every field and every property. */
    @Test
    public void testCopyConstructorDeepCopy() {
        company.addProperty(new Property("Unit A", "Bethesda", 2100.0, "Lee"));
        company.addProperty(new Property("Unit B", "Bethesda", 1950.25, "Kim"));
        ManagementCompany copy = new ManagementCompany(company);

        assertEquals(company.getName(), copy.getName());
        assertEquals(company.getTaxId(), copy.getTaxId());
        assertEquals(company.getPropertyCount(), copy.getPropertyCount());
        assertEquals(company.totalRent(), copy.totalRent(), 0.001);
        assertEquals(company.toString(), copy.toString());
        assertNotSame(company.getProperty(0), copy.getProperty(0));

        // Adding to the copy does not change the original
        copy.addProperty(new Property("Unit C", "Wheaton", 1400.0, "Patel"));
        assertEquals(2, company.getPropertyCount());
    }

    /** getProperty returns null for an index that is not in use. */
    @Test
    public void testGetPropertyBadIndex() {
        assertNull(company.getProperty(0));
        assertNull(company.getProperty(-1));
    }

    /** toString lists the company, each property, and the total. */
    @Test
    public void testToString() {
        company.addProperty(new Property("Unit A", "Bethesda", 2100.0, "Lee"));
        String expected = "Management Company: Bay Homes (Tax ID: 987-65-4321)\n"
                + "Properties:\n"
                + "0: Unit A, Bethesda, Rent: $2100.00, Owner: Lee\n"
                + "Total Rent: $2100.00";
        assertEquals(expected, company.toString());
    }
}
