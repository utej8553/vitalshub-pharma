package org.utej.pharmabackend.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.utej.pharmabackend.Model.Pharmacy;
import org.utej.pharmabackend.Repository.PharmacyRepository;

import java.util.List;
import java.util.Optional;

@Service
public class PharmacyService {
    private final PharmacyRepository pharmacyRepository;

    public PharmacyService(PharmacyRepository pharmacyRepository) {
        this.pharmacyRepository = pharmacyRepository;
    }

    // Create / Update
    public Pharmacy savePharmacy(Pharmacy pharmacy) {
        return pharmacyRepository.save(pharmacy);
    }

    // Read all
    public List<Pharmacy> getAllPharmacies() {
        return pharmacyRepository.findAll();
    }

    // Read by ID
    public Optional<Pharmacy> getPharmacyById(String id) {
        return pharmacyRepository.findById(id);
    }

    // Delete
    public void deletePharmacy(String id) {
        pharmacyRepository.deleteById(id);
    }

    public Optional<Pharmacy> findByEmail(String email) {
        return pharmacyRepository.findByEmail(email);
    }

    public boolean isPharmacyOwnedByUser(String pharmacyId, String email) {
        return pharmacyRepository.findById(pharmacyId)
                .map(pharmacy -> pharmacy.getEmail().equals(email))
                .orElse(false);
    }

}
