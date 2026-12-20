package transferobjects;

/**
 * OttawaPostalCode – Data Transfer Object (DTO) representing a single record
 * in the {@code ottawapostalcodes} database table.
 *
 * Each instance of this class corresponds to a Forward Sortation Area (FSA)
 * and includes the associated city, province, and geographic coordinates.
 *
 * This class follows the standard DTO pattern — it contains private fields,
 * public getters and setters, and no business logic.
 *
 * Fields:
 * 
 * fsa – The Forward Sortation Area code (e.g., "K2G").
 *   city – The city name associated with the FSA.
 *   province – The province name (typically "Ontario").
 *   latitude – The geographic latitude coordinate.
 *   longitude – The geographic longitude coordinate.
 * 
 *
 * <p><b>Usage:</b> This class is used by DAO classes such as
 * {@code OttawaPostalCodeDAOImpl} to transfer data between the database
 * and application layers.</p>
 *
 * @author Hasan Alzangana
 * @version 1.0
 * @since 2025-10-08
 */
public class OttawaPostalCode {

    /** The Forward Sortation Area (FSA) code (e.g., "K2G"). */
    private String fsa;

    /** The city name associated with the FSA. */
    private String city;

    /** The province name (typically "Ontario"). */
    private String province;

    /** The geographic latitude coordinate of the FSA. */
    private double latitude;

    /** The geographic longitude coordinate of the FSA. */
    private double longitude;

    /**
     * Default constructor.
     *
     * <p>Creates an empty {@code OttawaPostalCode} object with default values.</p>
     */
    public OttawaPostalCode() {}

    /**
     * Constructs an {@code OttawaPostalCode} object with all attributes initialized.
     *
     * @param fsa       The Forward Sortation Area (FSA) code (e.g., "K2G").
     * @param city      The city name.
     * @param province  The province name.
     * @param latitude  The latitude coordinate.
     * @param longitude The longitude coordinate.
     */
    public OttawaPostalCode(String fsa, String city, String province, double latitude, double longitude) {
        this.fsa = fsa;
        this.city = city;
        this.province = province;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    /**
     * Gets the Forward Sortation Area (FSA) code.
     *
     * @return The FSA code.
     */
    public String getFsa() {
        return fsa;
    }

    /**
     * Sets the Forward Sortation Area (FSA) code.
     *
     * @param fsa The FSA code to set.
     */
    public void setFsa(String fsa) {
        this.fsa = fsa;
    }

    /**
     * Gets the city name.
     *
     * @return The city name.
     */
    public String getCity() {
        return city;
    }

    /**
     * Sets the city name.
     *
     * @param city The city name to set.
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Gets the province name.
     *
     * @return The province name.
     */
    public String getProvince() {
        return province;
    }

    /**
     * Sets the province name.
     *
     * @param province The province name to set.
     */
    public void setProvince(String province) {
        this.province = province;
    }

    /**
     * Gets the latitude coordinate.
     *
     * @return The latitude value.
     */
    public double getLatitude() {
        return latitude;
    }

    /**
     * Sets the latitude coordinate.
     *
     * @param latitude The latitude value to set.
     */
    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    /**
     * Gets the longitude coordinate.
     *
     * @return The longitude value.
     */
    public double getLongitude() {
        return longitude;
    }

    /**
     * Sets the longitude coordinate.
     *
     * @param longitude The longitude value to set.
     */
    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }
}
