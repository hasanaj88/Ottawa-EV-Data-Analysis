package transferobjects;

/**
 * EvCount – Data Transfer Object (DTO) representing a single record
 * in the evcounts database table.
 * 
 * Each instance of this class corresponds to a Forward Sortation Area (FSA)
 * and its associated counts of Battery Electric Vehicles (BEV),
 * Plug-in Hybrid Electric Vehicles (PHEV), and the total number of EVs.
 * 
 * This class follows the standard DTO pattern — it contains
 * private fields, public getters and setters, and no business logic.
 *
 * Fields:
 * 
 *   fsa – The Forward Sortation Area code (e.g., "K2G").
 *   bev – The number of Battery Electric Vehicles.
 *   phev – The number of Plug-in Hybrid Electric Vehicles.
 *   totalEv – The total number of electric vehicles (BEV + PHEV).
 * 
 *
 * @author Hasan Alzangana
 * @version 1.0
 * @since 2025-10-08
 */
public class EvCount {

    /**
     * The Forward Sortation Area (FSA) code, e.g., "K2G". 
     */
    
    private String fsa;

    /** 
     * The number of Battery Electric Vehicles (BEV). 
     */
    private int bev;

    /** 
     * The number of Plug-in Hybrid Electric Vehicles (PHEV). 
     */
    private int phev;

    /** 
     * The total number of Electric Vehicles (BEV + PHEV). 
     */
    private int totalEv;

    /**
     * Default constructor.
     * 
     * Creates an empty {@code EvCount} object with default values.
     */
    public EvCount() {}

    /**
     * Parameterized constructor for creating a fully initialized {@code EvCount} object.
     *
     * @param fsa      The Forward Sortation Area code (e.g., "K2G").
     * @param bev      The number of Battery Electric Vehicles.
     * @param phev     The number of Plug-in Hybrid Electric Vehicles.
     * @param totalEv  The total number of Electric Vehicles (BEV + PHEV).
     */
    public EvCount(String fsa, int bev, int phev, int totalEv) {
        this.fsa = fsa;
        this.bev = bev;
        this.phev = phev;
        this.totalEv = totalEv;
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
     * Gets the number of Battery Electric Vehicles (BEV).
     *
     * @return The number of BEVs.
     */
    public int getBev() { 
        return bev; 
    }

    /**
     * Sets the number of Battery Electric Vehicles (BEV).
     *
     * @param bev The number of BEVs to set.
     */
    public void setBev(int bev) { 
        this.bev = bev; 
    }

    /**
     * Gets the number of Plug-in Hybrid Electric Vehicles (PHEV).
     *
     * @return The number of PHEVs.
     */
    public int getPhev() { 
        return phev; 
    }

    /**
     * Sets the number of Plug-in Hybrid Electric Vehicles (PHEV).
     *
     * @param phev The number of PHEVs to set.
     */
    public void setPhev(int phev) { 
        this.phev = phev; 
    }

    /**
     * Gets the total number of Electric Vehicles (BEV + PHEV).
     *
     * @return The total number of Electric Vehicles.
     */
    public int getTotalEv() { 
        return totalEv; 
    }

    /**
     * Sets the total number of Electric Vehicles (BEV + PHEV).
     *
     * @param totalEv The total number of Electric Vehicles to set.
     */
    public void setTotalEv(int totalEv) { 
        this.totalEv = totalEv; 
    }
}