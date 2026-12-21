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

/**
 * A single rental property.
 *
 * @author Brian Gomes
 */
public class Property {

    private String propertyName;
    private String city;
    private double rentAmount;
    private String owner;

    /**
     * Default constructor. Text fields start empty and the rent starts at 0.
     */
    public Property() {
        this("", "", 0.0, "");
    }

    /**
     * Creates a property with every field supplied.
     *
     * @param propertyName the property name
     * @param city         the city the property is in
     * @param rentAmount   the monthly rent in dollars
     * @param owner        the owner's name
     */
    public Property(String propertyName, String city, double rentAmount, String owner) {
        this.propertyName = propertyName;
        this.city = city;
        this.rentAmount = rentAmount;
        this.owner = owner;
    }

    /**
     * Copy constructor. Makes a new Property with the same field values as
     * another one, so changing the copy does not change the original.
     *
     * @param other the property to copy
     */
    public Property(Property other) {
        this(other.propertyName, other.city, other.rentAmount, other.owner);
    }

    /** @return the property name */
    public String getPropertyName() { return propertyName; }

    /** @param propertyName the new property name */
    public void setPropertyName(String propertyName) { this.propertyName = propertyName; }

    /** @return the city */
    public String getCity() { return city; }

    /** @param city the new city */
    public void setCity(String city) { this.city = city; }

    /** @return the monthly rent in dollars */
    public double getRentAmount() { return rentAmount; }

    /** @param rentAmount the new monthly rent in dollars */
    public void setRentAmount(double rentAmount) { this.rentAmount = rentAmount; }

    /** @return the owner's name */
    public String getOwner() { return owner; }

    /** @param owner the new owner's name */
    public void setOwner(String owner) { this.owner = owner; }

    /**
     * Describes the property on one line, for example
     * "Sunset Villa, Rockville, Rent: $1500.00, Owner: Alice Smith".
     *
     * @return the property information as text
     */
    @Override
    public String toString() {
        return String.format(Locale.US, "%s, %s, Rent: $%.2f, Owner: %s",
                propertyName, city, rentAmount, owner);
    }
}
