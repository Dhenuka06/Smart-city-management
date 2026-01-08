package com.city.controller;

import com.city.model.CitizenComplaint;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.List;
import java.util.ArrayList;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * REST Controller for Citizen Complaints.
 * NOTE: Data is stored in-memory (not persistent) to simulate a running backend 
 * without a database connection.
 */
@RestController
@RequestMapping("/api/citizen")
public class CitizenController {

    // 1. IN-MEMORY STORAGE: Thread-safe list acting as the 'database' table.
    // It is static so all requests share the same data.
    private static final List<CitizenComplaint> COMPLAINTS_DATA = new CopyOnWriteArrayList<>();
    
    // Auto-incrementing ID generator
    private static final AtomicInteger ID_COUNTER = new AtomicInteger(3);

    // Helper record for the successful JSON response body
    private record ComplaintResponse(String msg, CitizenComplaint complaint) {}

    // Initialize mock data when the controller is first loaded
    static {
        COMPLAINTS_DATA.add(new CitizenComplaint(
            "C001", 
            Instant.now().minusSeconds(86400 * 5), 
            "Loud construction noise near the public library after hours.", 
            "Jane Doe", 
            "456 Oak Ave", 
            "jane.doe@example.com", 
            true, 
            Optional.of(Instant.now().minusSeconds(86400 * 2)))
        );
        COMPLAINTS_DATA.add(new CitizenComplaint(
            "C002", 
            Instant.now(), 
            "Pothole on Main Street near the intersection with 3rd Ave.", 
            "John Smith", 
            "123 Elm St", 
            "john.smith@example.com", 
            false, 
            Optional.empty())
        );
    }
 
    /**
     * Handles the complaint submission (replaces the POST route in citizen.js).
     * Saves the complaint to the in-memory list.
     */
    @PostMapping("/complaint")
    public ResponseEntity<?> fileComplaint(@RequestBody CitizenComplaint newComplaint) {
 
        // Simple server-side validation
        if (newComplaint.complaintText() == null ||
            newComplaint.complaintText().isBlank()) {
            return ResponseEntity.badRequest().body("Complaint text is required.");
        }
 
        // 2. Generate a new ID and current timestamp
        String newId = "C" + String.format("%03d", ID_COUNTER.getAndIncrement());

        // Create the final complaint object
        CitizenComplaint complaintToSave = new CitizenComplaint(
            newId, 
            Instant.now(), 
            newComplaint.complaintText(),
            newComplaint.fullName(),
            newComplaint.address(),
            newComplaint.contact(),
            false, // isSolved is always false when filed
            Optional.empty()
        );

        // 3. Save the complaint to the in-memory list (simulating a database save)
        COMPLAINTS_DATA.add(complaintToSave);

        return ResponseEntity.ok(
            new ComplaintResponse("Complaint filed successfully!", complaintToSave)
        );
    }
 
    /**
     * Endpoint to retrieve all complaints from the in-memory list.
     * This simulates the database fetch operation.
     */
    @GetMapping("/complaints")
    public ResponseEntity<List<CitizenComplaint>> getComplaints() {
 
        // Return the full list of complaints
        return ResponseEntity.ok(COMPLAINTS_DATA); 
    }
}