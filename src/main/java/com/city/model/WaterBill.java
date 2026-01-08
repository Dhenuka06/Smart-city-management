package com.city.model;

import java.util.List;

/**
 * Represents a full water bill record, mirroring ElectricBill structure.
 */
public record WaterBill(
    String month,
    Boolean isCurrent,
    Double totalBill,
    Boolean paid,
    List<BillItem> items,
    Double taxRate,
    Double taxAmount
) {}