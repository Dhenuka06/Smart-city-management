package com.city.controller;

import com.city.model.ElectricBill;
import com.city.model.WaterBill;
import com.city.model.ConsolidatedBill;
import com.city.model.BillItem;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Arrays;
import java.util.List;

/**
 * REST Controller for Utility Bills.
 * This provides the data to the utility.html frontend page.
 */
@RestController
@RequestMapping("/api/utility")
public class UtilityController {

    // Helper record to match the expected JSON structure on the frontend 
    private record UtilityData(
        List<ElectricBill> electricityBills, 
        List<WaterBill> waterBills, 
        List<ConsolidatedBill> consolidated
    ) {}

    @GetMapping("/consolidated-bills")
    public ResponseEntity<UtilityData> getConsolidatedBills() {
        
        // --- MOCK DATA FOR FRONTEND CONSUMPTION ---

        ElectricBill eBill = new ElectricBill(
            "Oct 2025", true, 450.75, false, 
            Arrays.asList(new BillItem("Usage (400 kWh)", 400.0), new BillItem("Service Fee", 20.0)),
            0.10, 30.75
        );
        
        WaterBill wBill = new WaterBill(
            "Oct 2025", true, 85.00, false, 
            Arrays.asList(new BillItem("Water Usage (8k L)", 70.0), new BillItem("Sewer Fee", 10.0)),
            0.05, 5.0
        );

        ConsolidatedBill cBill = new ConsolidatedBill(
            "Oct 2025", Instant.now().plusSeconds(86400 * 15), 
            eBill.totalBill(), wBill.totalBill(), 
            eBill.totalBill() + wBill.totalBill(), 
            false
        );

        UtilityData responseData = new UtilityData(
            Arrays.asList(eBill), 
            Arrays.asList(wBill), 
            Arrays.asList(cBill)
        );
        
        return ResponseEntity.ok(responseData);
    }
}