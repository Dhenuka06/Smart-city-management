package com.city.model;

import java.util.List;

/**
 * Represents a full electricity bill record.
 */
public record ElectricBill(
    String month,
    Boolean isCurrent,
    Double totalBill,
    Boolean paid,
    List<BillItem> items,
    Double taxRate,
    Double taxAmount
) {}