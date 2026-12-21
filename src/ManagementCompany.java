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
 * A management company that manages up to MAX_PROPERTIES properties.
 * The company "has-a" array of Property objects (aggregation).
 *
 * @author Brian Gomes
 */
public class ManagementCompany {

    /** The most properties one company can hold. */
    public static final int MAX_PROPERTIES = 5;

    /** Returned by addProperty when the property cannot be added. */
    public static final int ERROR_CODE = -1;

    private String name;
    private String taxId;
    private Property[] properties;
    private int propertyCount;

    /**
     * Creates a company with no properties.
     *
     * @param name  the company name
     * @param taxId the company tax ID
     */
    public ManagementCompany(String name, String taxId) {
        this.name = name;
        this.taxId = taxId;
        this.properties = new Property[MAX_PROPERTIES];
        this.propertyCount = 0;
    }

    /**
     * Copy constructor. Makes a deep copy: every Property in the array is
     * copied with the Property copy constructor, so the two companies never
     * share a Property object.
     *
     * @param other the company to copy
     */
    public ManagementCompany(ManagementCompany other) {
        this(other.name, other.taxId);
        for (int i = 0; i < other.propertyCount; i++) {
            properties[i] = new Property(other.properties[i]);
        }
        propertyCount = other.propertyCount;
    }

    /**
     * Adds a copy of a property to the next open spot in the array.
     *
     * @param p the property to add
     * @return the index where the property was stored, or ERROR_CODE (-1)
     *         if the array is full or p is null
     */
    public int addProperty(Property p) {
        if (p == null || propertyCount >= MAX_PROPERTIES) {
            return ERROR_CODE;
        }
        properties[propertyCount] = new Property(p);
        propertyCount++;
        return propertyCount - 1;
    }

    /**
     * Adds up the rent of every property in the company.
     *
     * @return the total monthly rent
     */
    public double totalRent() {
        double total = 0.0;
        for (int i = 0; i < propertyCount; i++) {
            total += properties[i].getRentAmount();
        }
        return total;
    }

    /** @return how many properties the company holds right now */
    public int getPropertyCount() { return propertyCount; }

    /**
     * Checks whether the company can take more properties.
     *
     * @return true if the array is full
     */
    public boolean isFull() {
        return propertyCount >= MAX_PROPERTIES;
    }

    /**
     * Returns a copy of the property at an index, so code outside this
     * class cannot change the company's own Property objects.
     *
     * @param index the position, from 0 to getPropertyCount() - 1
     * @return a copy of the property, or null if the index is not used
     */
    public Property getProperty(int index) {
        if (index < 0 || index >= propertyCount) {
            return null;
        }
        return new Property(properties[index]);
    }

    /** @return the company name */
    public String getName() { return name; }

    /** @param name the new company name */
    public void setName(String name) { this.name = name; }

    /** @return the company tax ID */
    public String getTaxId() { return taxId; }

    /** @param taxId the new company tax ID */
    public void setTaxId(String taxId) { this.taxId = taxId; }

    /**
     * Summarizes the company, lists each property with its index, and ends
     * with the total rent.
     *
     * @return the company information as text
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Management Company: ").append(name)
          .append(" (Tax ID: ").append(taxId).append(")\n");
        sb.append("Properties:\n");
        if (propertyCount == 0) {
            sb.append("(none)\n");
        }
        for (int i = 0; i < propertyCount; i++) {
            sb.append(i).append(": ").append(properties[i]).append("\n");
        }
        sb.append(String.format(Locale.US, "Total Rent: $%.2f", totalRent()));
        return sb.toString();
    }
}
