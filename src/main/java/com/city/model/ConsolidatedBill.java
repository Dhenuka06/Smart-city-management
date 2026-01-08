package com.city.model;

import java.time.Instant;

/**
 * Represents a consolidated bill summarizing electricity and water charges.
 */
public record ConsolidatedBill(
    String month,
    Instant dueDate,
    Double electricityCharge,
    Double waterCharge,
    Double totalDue,
    Boolean paid
) {}