package org.utej.pharmabackend.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.utej.pharmabackend.Model.Medicine;
import org.utej.pharmabackend.Model.Pharmacy;
import org.utej.pharmabackend.PharmaBackendApplication;
import org.utej.pharmabackend.Service.MedicineService;
import org.utej.pharmabackend.Service.PharmacyService;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/medicine")
public class MedicineController {
    private final MedicineService medicineService;
    private final PharmacyService pharmacyService;

    public MedicineController(MedicineService medicineService, PharmacyService pharmacyService) {
        this.medicineService = medicineService;
        this.pharmacyService = pharmacyService;
    }

    // Create
    @PostMapping
    public ResponseEntity<Medicine> createMedicine(@RequestBody Medicine medicine, Authentication authentication) {
        String email = authentication.getName(); // comes from JwtAuthFilter
        Pharmacy pharmacy = pharmacyService.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Pharmacy not found"));

        medicine.setPharmacy(pharmacy);
        return ResponseEntity.ok(medicineService.saveMedicine(medicine));
    }

    // Get All
    @GetMapping
    public ResponseEntity<List<Medicine>> getAllMedicines(Authentication authentication) {
        String email = authentication.getName();
        Pharmacy pharmacy = pharmacyService.findByEmail(email).orElseThrow(() -> new RuntimeException("Pharmacy not found"));
        List<Medicine> medicines = medicineService.getMedicinesByPharmacy(pharmacy.getPharmacyId());

        return ResponseEntity.ok(medicines);
    }

    // Get by ID
    @GetMapping("/{id}")
    public ResponseEntity<Medicine> getMedicineById(@PathVariable String id) {
        return medicineService.getMedicineById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Get by Pharmacy ID
    @GetMapping("/pharmacy/{pharmacyId}")
    public ResponseEntity<List<Medicine>> getMedicinesByPharmacy(@PathVariable String pharmacyId) {
        return ResponseEntity.ok(medicineService.getMedicinesByPharmacy(pharmacyId));
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<Medicine> updateMedicine(@PathVariable String id, @RequestBody Medicine updatedMedicine, Authentication authentication) {
        String email = authentication.getName();
        Pharmacy pharmacy = pharmacyService.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Pharmacy not found"));

        return medicineService.getMedicineById(id)
                .map(existing -> {
                    // check ownership
                    if (!existing.getPharmacy().getPharmacyId().equals(pharmacy.getPharmacyId())) {
                        return new ResponseEntity<Medicine>(HttpStatus.FORBIDDEN);
                    }
                    updatedMedicine.setMedicineId(id);
                    updatedMedicine.setPharmacy(pharmacy); // keep the same pharmacy
                    return ResponseEntity.ok(medicineService.saveMedicine(updatedMedicine));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMedicine(@PathVariable String id, Authentication authentication) {
        String email = authentication.getName();
        Pharmacy pharmacy = pharmacyService.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Pharmacy not found"));

        // Find the medicine and verify its existence
        Medicine medicine = medicineService.getMedicineById(id)
                .orElseThrow(() -> new RuntimeException("Medicine not found"));

        // Check if the medicine belongs to the authenticated pharmacy
        if (!medicine.getPharmacy().getPharmacyId().equals(pharmacy.getPharmacyId())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        // If all checks pass, delete the medicine
        medicineService.deleteMedicine(id);

        return ResponseEntity.noContent().build();
    }
    // Search Medicines by keyword
    @GetMapping("/search")
    public ResponseEntity<List<Medicine>> searchMedicines(@RequestParam String keyword, Authentication authentication) {
        String email = authentication.getName();
        Pharmacy pharmacy = pharmacyService.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Pharmacy not found"));

        List<Medicine> results = medicineService.searchMedicines(keyword, pharmacy.getPharmacyId());
        return ResponseEntity.ok(results);
    }




}
