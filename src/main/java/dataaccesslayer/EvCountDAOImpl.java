package dataaccesslayer;

import transferobjects.EvCount;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * {@code EvCountDAOImpl} is the Data Access Object (DAO) implementation
 * responsible for retrieving electric vehicle (EV) count data from the
 * {@code evcounts} database table.
 *
 * This class follows the DAO pattern to isolate SQL code and
 * database access logic from the business layer.
 *
 * It interacts with the database using the {@link DataSource} class,
 * and maps query results to {@link EvCount} transfer objects (DTOs).
 *
 * @author Hasan Alzangana
 * @version 1.0
 * @since 2025-10-08
 */
public class EvCountDAOImpl implements EvCountDAO {

    /**
     * Default constructor.
     *
     * Creates an {@code EvCountDAOImpl} instance. No initialization logic is required
     * since database connectivity is handled by {@link DataSource}.
     */
    public EvCountDAOImpl() {}

    /**
     * Retrieves a single EV count record by Forward Sortation Area (FSA) code.
     *
     * This method uses a parameterized SQL query with a
     * {@link PreparedStatement} to prevent SQL injection.
     *
     * @param fsa The Forward Sortation Area (e.g., "K2G") to search for.
     * @return An {@link EvCount} object representing the matching record,
     *         or {@code null} if no record exists for the specified FSA.
     * @throws RuntimeException if a database access error occurs.
     */
    @Override
    public EvCount getByFsa(String fsa) {
        final String sql = "SELECT Fsa, Bev, Phev, TotalEv FROM evcounts WHERE Fsa = ?";

        try (Connection cn = DataSource.getInstance().getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, fsa);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    // Create and return a populated EvCount object
                    return new EvCount(
                        rs.getString("Fsa"),
                        rs.getInt("Bev"),
                        rs.getInt("Phev"),
                        rs.getInt("TotalEv")
                    );
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("EvCountDAOImpl.getByFsa failed: " + e.getMessage(), e);
        }

        return null; // No matching record found
    }

    /**
     * Retrieves all EV count records from the {@code evcounts} table.
     *
     * Executes a SQL SELECT query to fetch all rows and maps each result
     * to an {@link EvCount} object. The results are ordered by FSA code.
     *
     * @return A list of {@link EvCount} objects containing all EV count data.
     *         Returns an empty list if no records are found.
     * @throws RuntimeException if a database access error occurs.
     */
    @Override
    public List<EvCount> getAll() {
        final String sql = "SELECT Fsa, Bev, Phev, TotalEv FROM evcounts ORDER BY Fsa";
        List<EvCount> list = new ArrayList<>();

        try (Connection cn = DataSource.getInstance().getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                // Map each record to an EvCount DTO and add to the list
                list.add(new EvCount(
                    rs.getString("Fsa"),
                    rs.getInt("Bev"),
                    rs.getInt("Phev"),
                    rs.getInt("TotalEv")
                ));
            }

        } catch (SQLException e) {
            throw new RuntimeException("EvCountDAOImpl.getAll failed: " + e.getMessage(), e);
        }

        return list;
    }
}
