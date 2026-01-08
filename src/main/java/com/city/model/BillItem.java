package com.city.model;

/**
 * Represents an itemized cost, e.g., "A/C (200 kWh)".
 */
public record BillItem(
    String name,
    Double cost
) {}