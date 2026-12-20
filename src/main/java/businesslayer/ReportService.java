package businesslayer;

import dataaccesslayer.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * {@code ReportService} – Provides reporting functionality to display
 * Electric Vehicle (EV) counts and postal code information.
 *
 * <p>This class belongs to the <b>Business Layer</b> and acts as an intermediary
 * between the user interface (or test runner) and the Data Access Layer (DAL).</p>
 *
 * <p>It connects to the database via the {@link DataSource} singleton,
 * executes SQL statements, and prints formatted reports directly to the console.</p>
 *
 * <p>Reports generated:</p>
 * <ul>
 *   <li><b>EV counts per FSA (Forward Sortation Area):</b> Displays BEV, PHEV, and totals.</li>
 *   <li><b>Algonquin College region postal codes:</b> Lists all records with FSA beginning with “K2G”.</li>
 * </ul>
 *
 * <p>All results are printed in a readable, tabular format.</p>
 *
 * @author Hasan Alzangana
 * @version 1.0
 * @since 2025-10-08
 */
public class ReportService {

    /**
     * Default constructor for {@code ReportService}.
     *
     * <p>Initializes the reporting service. No parameters or initialization logic
     * are required since this class interacts with the {@link DataSource} directly.</p>
     */
    public ReportService() {}

    /**
     * Prints EV counts per Forward Sortation Area (FSA).
     *
     * <p>This method performs an SQL <b>INNER JOIN</b> between the following tables:</p>
     * <ul>
     *   <li>{@code ottawapostalcodes} – contains FSA and city information.</li>
     *   <li>{@code evcounts} – contains Battery Electric Vehicle (BEV) and Plug-in Hybrid (PHEV) data.</li>
     * </ul>
     *
     * <p>Each row displays the FSA, city name, BEV, PHEV, and total EV count.
     * The method also calculates and prints the total BEV, PHEV, and TotalEV values
     * across all FSAs at the end of the report.</p>
     */
    public void printJoinWithTotals() {
        int totalBev = 0;
        int totalPhev = 0;
        int totalEv = 0;

        try (Connection conn = DataSource.getInstance().getConnection();
             Statement stmt = conn.createStatement()) {

            // SQL join query combining FSA and EV data
            String sql = """
                SELECT o.fsa, o.city, e.bev, e.phev, (e.bev + e.phev) AS totalEV
                FROM ottawapostalcodes o
                JOIN evcounts e ON o.fsa = e.fsa
                ORDER BY o.fsa;
            """;

            // Print report header
            System.out.println("Joined Ottawa FSAs + EV counts with totals:");
            System.out.printf("%-5s %-45s %7s %7s %8s%n", "FSA", "City", "BEV", "PHEV", "TotalEV");
            System.out.println("--------------------------------------------------------------------------");

            // Execute query and process results
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                String fsa = rs.getString("fsa");
                String city = rs.getString("city");
                int bev = rs.getInt("bev");
                int phev = rs.getInt("phev");
                int total = bev + phev;

                totalBev += bev;
                totalPhev += phev;
                totalEv += total;

                // Limit city name length for better formatting
                if (city.length() > 43) {
                    city = city.substring(0, 43);
                }

                System.out.printf("%-5s %-45s %7d %7d %8d%n", fsa, city, bev, phev, total);
            }

            // Print column totals
            System.out.printf("%n%-51s %7d %7d %8d%n", "Totals:", totalBev, totalPhev, totalEv);
            System.out.println();

        } catch (Exception e) {
            System.err.println("Error generating EV counts report: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Prints all Ottawa postal code rows for the Algonquin College region (K2G).
     *
     * <p>This method queries the {@code ottawapostalcodes} table for records
     * whose FSA begins with “K2G” and prints each record’s FSA, city, province,
     * latitude, and longitude in a formatted table.</p>
     */
    public void printAlgonquinPostalRows() {
        try (Connection conn = DataSource.getInstance().getConnection();
             Statement stmt = conn.createStatement()) {

            String sql = """
                SELECT fsa, city, province, latitude, longitude
                FROM ottawapostalcodes
                WHERE fsa LIKE 'K2G%';
            """;

            // Print report header
            System.out.println("Ottawa Postal Code rows for Algonquin (K2G):");
            System.out.printf("%-5s %-35s %-10s %10s %11s%n",
                    "FSA", "City", "Province", "Latitude", "Longitude");
            System.out.println("---------------------------------------------------------------");

            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                System.out.printf("%-5s %-35s %-10s %10.4f %11.4f%n",
                        rs.getString("fsa"),
                        rs.getString("city"),
                        rs.getString("province"),
                        rs.getDouble("latitude"),
                        rs.getDouble("longitude"));
            }

        } catch (Exception e) {
            System.err.println("Error generating K2G postal code report: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
