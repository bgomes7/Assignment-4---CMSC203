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

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests the Property constructors, copy constructor, getters, setters,
 * and toString.
 *
 * @author Brian Gomes
 */
public class PropertyJUnitTestStudent {

    private Property property;

    /** Creates a fresh property before each test. */
    @BeforeEach
    public void setUp() {
        property = new Property("Maple Court", "Germantown", 2250.50, "Nadia Rahman");
    }

    /** The default constructor leaves the text empty and the rent at 0. */
    @Test
    public void testDefaultConstructor() {
        Property empty = new Property();
        assertEquals("", empty.getPropertyName());
        assertEquals("", empty.getCity());
        assertEquals(0.0, empty.getRentAmount(), 0.001);
        assertEquals("", empty.getOwner());
    }

    /** The parameterized constructor stores every field. */
    @Test
    public void testParameterizedConstructor() {
        assertEquals("Maple Court", property.getPropertyName());
        assertEquals("Germantown", property.getCity());
        assertEquals(2250.50, property.getRentAmount(), 0.001);
        assertEquals("Nadia Rahman", property.getOwner());
    }

    /** The copy has the same values but is a different object. */
    @Test
    public void testCopyConstructor() {
        Property copy = new Property(property);
        assertNotSame(property, copy);
        assertEquals(property.toString(), copy.toString());
    }

    /** Changing the copy does not change the original. */
    @Test
    public void testCopyIsIndependent() {
        Property copy = new Property(property);
        copy.setRentAmount(999.0);
        copy.setOwner("Someone Else");
        assertEquals(2250.50, property.getRentAmount(), 0.001);
        assertEquals("Nadia Rahman", property.getOwner());
    }

    /** Each setter changes its field. */
    @Test
    public void testSetters() {
        property.setPropertyName("Oak Ridge");
        property.setCity("Silver Spring");
        property.setRentAmount(1800.0);
        property.setOwner("Tomas Diaz");
        assertEquals("Oak Ridge, Silver Spring, Rent: $1800.00, Owner: Tomas Diaz",
                property.toString());
    }

    /** toString uses two decimal places. */
    @Test
    public void testToString() {
        assertEquals("Maple Court, Germantown, Rent: $2250.50, Owner: Nadia Rahman",
                property.toString());
    }
}
