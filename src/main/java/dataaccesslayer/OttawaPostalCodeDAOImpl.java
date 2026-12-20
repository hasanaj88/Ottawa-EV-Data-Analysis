package dataaccesslayer;

import transferobjects.OttawaPostalCode;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implements {@link OttawaPostalCodeDAO} to handle Ottawa postal code data access.
 */
public class OttawaPostalCodeDAOImpl implements OttawaPostalCodeDAO {
    /** 
     * Default constructor.
     */
    public OttawaPostalCodeDAOImpl() {}



    /**
     * Retrieves a single Ottawa postal code record from the database
     * based on the specified Forward Sortation Area (FSA).
     * The method uses a parameterized SQL query to prevent SQL injection.
     * It creates an {@link OttawaPostalCode} object from the query result.
     * @param fsa The Forward Sortation Area (e.g., "K2G") to search for.
     * @return An {@link OttawaPostalCode} object representing the record found,
     *         or {@code null} if the specified FSA does not exist.
     * @throws RuntimeException if a {@link SQLException} occurs during query execution.
     */
    @Override
    public OttawaPostalCode getByFsa(String fsa) {
        String sql = "SELECT Fsa, City, Province, Latitude, Longitude FROM ottawapostalcodes WHERE Fsa = ?";

        try (Connection cn = DataSource.getInstance().getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            // Bind the FSA parameter to the SQL query
            ps.setString(1, fsa);

            // Execute query and map result to transfer object
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new OttawaPostalCode(
                        rs.getString("Fsa"),
                        rs.getString("City"),
                        rs.getString("Province"),
                        rs.getDouble("Latitude"),
                        rs.getDouble("Longitude"));
                }
                return null;
            }

        } catch (SQLException e) {
            throw new RuntimeException("getByFsa failed", e);
        }
    }

    /**
     * Retrieves all Ottawa postal code records from the database.
     * 
     * Executes a SQL SELECT query ordered by FSA and maps each row
     * to an {@link OttawaPostalCode} object.
     *
     * @return A {@link List} of {@link OttawaPostalCode} objects containing all
     *         records from the database, or an empty list if no data exists.
     * @throws RuntimeException if a {@link SQLException} occurs during query execution.
     */
    @Override
    public List<OttawaPostalCode> getAll() {
        String sql = "SELECT Fsa, City, Province, Latitude, Longitude FROM ottawapostalcodes ORDER BY Fsa";
        List<OttawaPostalCode> list = new ArrayList<>();

        try (Connection cn = DataSource.getInstance().getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            // Iterate through result set and add each record to the list
            while (rs.next()) {
                list.add(new OttawaPostalCode(
                    rs.getString("Fsa"),
                    rs.getString("City"),
                    rs.getString("Province"),
                    rs.getDouble("Latitude"),
                    rs.getDouble("Longitude")));
            }

        } catch (SQLException e) {
            throw new RuntimeException("getAll failed", e);
        }

        return list;
    }
}
