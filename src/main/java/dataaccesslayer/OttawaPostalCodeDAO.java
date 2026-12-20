package dataaccesslayer;

import java.util.List;
import transferobjects.OttawaPostalCode;

/**
 * OttawaPostalCodeDAO – Data Access Object (DAO) interface
 * for retrieving Ottawa postal code data from the database.
 * 
 * This interface defines operations that can be performed on
 * the ottawapostalcodes table.
 * 
 * It follows the DAO (Data Access Object) design pattern
 * to separate database access logic from business logic.
 *
 * Responsibilities:
 * 
 *   Retrieve a specific postal code record by FSA (Forward Sortation Area).
 *   Retrieve all postal code records for Ottawa.
 * 
 *
 * @author Hasan Alzangana
 * @version 1.0
 * @since 2025-10-08
 */
public interface OttawaPostalCodeDAO {

    /**
     * Retrieves a postal code record for a specific FSA (Forward Sortation Area).
     * 
     * This method is typically used when a program needs to display
     * information for a specific region, such as “K2G” for Algonquin College.
     *
     * @param fsa The Forward Sortation Area (e.g., "K2G") to look up.
     * @return An {@link OttawaPostalCode} object representing the record,
     *         or {@code null} if the specified FSA does not exist.
     */
    OttawaPostalCode getByFsa(String fsa);

    /**
     * Retrieves all Ottawa postal code records from the database.
     * 
     * This method is used for displaying or analyzing all FSAs
     * in the Ottawa region.
     *
     * @return A {@link List} of {@link OttawaPostalCode} objects
     *         containing all records in the database.
     */
    List<OttawaPostalCode> getAll();
}
