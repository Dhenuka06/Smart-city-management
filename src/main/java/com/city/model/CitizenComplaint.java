package com.city.model;

import java.time.Instant;
import java.util.Optional;

/**
 * Represents a citizen complaint object.
 * Removed MongoDB-specific annotations.
 */
public record CitizenComplaint(
    String id,
    Instant dateFiled,
    String complaintText,
    String fullName,
    String address,
    String contact,
    Boolean isSolved,
    Optional<Instant> dateSolved
) {}