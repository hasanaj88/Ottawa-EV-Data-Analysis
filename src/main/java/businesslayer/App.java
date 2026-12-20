package businesslayer;

/**
 * {@code App} – Main entry point for the EV Reporting Application.
 *
 * This class is responsible for launching the program and coordinating
 * the generation of reports by invoking methods from the {@link ReportService} class.
 *
 * It represents the Application Layer (also called the Presentation Layer)
 * in the multi-tier architecture used in this project. This layer
 * delegates all data handling to the Business Layer, which in turn
 * communicates with the Data Access Layer (DAO).
 *
 * Reports generated:
 * 
 * EV counts per Forward Sortation Area (FSA).
 * Postal code records for the Algonquin College region (K2G).
 * 
 *
 * @author Hasan Alzangana
 * @version 1.0
 * @since 2025-10-08
 */
public class App {

    /**
     * Default constructor.
     *
     * Creates an {@code App} instance. This constructor is not required for
     * application logic but included for Javadoc completeness and consistency
     * with Algonquin College’s coding documentation standards.
     */
    public App() {}

    /**
     * Main method – Entry point for the application.
     *
     * Initializes a {@link ReportService} object and calls the two report
     * generation methods:
     * 
     * {@link ReportService#printJoinWithTotals()} – Displays EV data joined with FSAs.
     * {@link ReportService#printAlgonquinPostalRows()} – Displays postal codes for K2G.
     * 
     *
     * @param args Command-line arguments (not used)
     */
    public static void main(String[] args) {
        ReportService svc = new ReportService();

        System.out.println("Joined Ottawa FSAs + EV counts with totals:");
        svc.printJoinWithTotals();

        System.out.println("\nOttawa Postal Code rows for Algonquin (K2G):");
        svc.printAlgonquinPostalRows();
    }
}
