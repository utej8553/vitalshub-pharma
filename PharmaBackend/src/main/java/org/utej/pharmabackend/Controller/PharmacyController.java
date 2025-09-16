package org.utej.pharmabackend.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.utej.pharmabackend.Model.Pharmacy;
import org.utej.pharmabackend.Service.PharmacyService;
import org.utej.pharmabackend.SpringSecurity.JwtUtil;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/pharmacy")
public class PharmacyController {
    private final PharmacyService pharmacyService;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public PharmacyController(PharmacyService pharmacyService,
                              PasswordEncoder passwordEncoder,
                              JwtUtil jwtUtil) {
        this.pharmacyService = pharmacyService;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }
    //signup
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody Pharmacy pharmacy) {
        // check if email already exists
        Optional<Pharmacy> existing = pharmacyService.findByEmail(pharmacy.getEmail());
        if (existing.isPresent()) {
            return ResponseEntity.badRequest().body("Email already registered");
        }

        // hash the password befox`re saving
        pharmacy.setPassword(passwordEncoder.encode(pharmacy.getPassword()));

        Pharmacy saved = pharmacyService.savePharmacy(pharmacy);
        return ResponseEntity.ok(saved);
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Pharmacy pharmacy) {
        Optional<Pharmacy> existing = pharmacyService.findByEmail(pharmacy.getEmail());
        if (existing.isEmpty()) {
            return ResponseEntity.badRequest().body("User not found");
        }

        Pharmacy dbPharmacy = existing.get();
        if (!passwordEncoder.matches(pharmacy.getPassword(), dbPharmacy.getPassword())) {
            return ResponseEntity.badRequest().body("Invalid credentials");
        }

        String token = jwtUtil.generateToken(dbPharmacy.getEmail());
        return ResponseEntity.ok(token);
    }



    // Get All
    @GetMapping
    public ResponseEntity<List<Pharmacy>> getAllPharmacies() {
        return ResponseEntity.ok(pharmacyService.getAllPharmacies());
    }

    // Get by ID
    @GetMapping("/{id}")
    public ResponseEntity<Pharmacy> getPharmacyById(@PathVariable String id) {
        return pharmacyService.getPharmacyById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<Pharmacy> updatePharmacy(@PathVariable String id, @RequestBody Pharmacy updatedPharmacy) {
        return pharmacyService.getPharmacyById(id)
                .map(pharmacy -> {
                    updatedPharmacy.setPharmacyId(id);
                    return ResponseEntity.ok(pharmacyService.savePharmacy(updatedPharmacy));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePharmacy(@PathVariable String id) {
        pharmacyService.deletePharmacy(id);
        return ResponseEntity.noContent().build();
    }
}
