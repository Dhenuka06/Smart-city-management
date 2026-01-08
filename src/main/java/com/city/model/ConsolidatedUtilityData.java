package com.city.model;

import java.util.List;

/**
 * The unified data structure returned by the Utility API endpoint.
 * Corresponds to the data expected by loadUtilityData() in the frontend.
 */
public record ConsolidatedUtilityData(
    List<ElectricBill> electricityBills,
    List<WaterBill> waterBills,
    List<ConsolidatedBill> consolidated
) {}