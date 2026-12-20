package dataaccesslayer;

import java.util.List;
import transferobjects.EvCount;

/**
 * EvCountDAO – Data Access Object (DAO) interface for the EV count data.
 * 
 * This interface defines the operations that can be performed on
 * Electric Vehicle (EV) count records stored in the database.
 * 
 * It follows the DAO design pattern, which separates the data
 * access logic from the business logic.
 *
 * Responsibilities:
 * 
 * Provide a method to retrieve a specific EV record by FSA.
 * Provide a method to retrieve all EV count records.
 * 
 *
 * @author Hasan Alzangana
 * @version 1.0
 * @since 2025-10-08
 */
public interface EvCountDAO {

    /**
     * Retrieves an Electric Vehicle (EV) count record from the database
     * for a specific Forward Sortation Area (FSA) code.
     *
     * @param fsa The Forward Sortation Area (e.g., "K2G") to search for.
     * @return An {@link EvCount} object representing the EV record
     *         for the specified FSA, or {@code null} if no record is found.
     */
    EvCount getByFsa(String fsa);

    /**
     * Retrieves all Electric Vehicle (EV) count records from the database.
     *
     * @return A {@link List} of {@link EvCount} objects containing
     *         all EV count records.
     */
    List<EvCount> getAll();
}
