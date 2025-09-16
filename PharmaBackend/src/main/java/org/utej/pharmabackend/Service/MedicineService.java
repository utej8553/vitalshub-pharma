package org.utej.pharmabackend.Service;

import org.springframework.stereotype.Service;
import org.utej.pharmabackend.Model.Medicine;
import org.utej.pharmabackend.Repository.MedicineRepository;

import java.util.List;
import java.util.Optional;

@Service
public class MedicineService {
    private final MedicineRepository medicineRepository;

    public MedicineService(MedicineRepository medicineRepository) {
        this.medicineRepository = medicineRepository;
    }

    // Create / Update
    public Medicine saveMedicine(Medicine medicine) {
        return medicineRepository.save(medicine);
    }

    // Read all
    public List<Medicine> getAllMedicines() {
        return medicineRepository.findAll();
    }

    // Read by ID
    public Optional<Medicine> getMedicineById(String id) {
        return medicineRepository.findById(id);
    }

    // Read by Pharmacy
    public List<Medicine> getMedicinesByPharmacy(String pharmacyId) {
        return medicineRepository.findByPharmacy_PharmacyId(pharmacyId);
    }

    // Delete
    public void deleteMedicine(String id) {
        medicineRepository.deleteById(id);
    }

    public List<Medicine> searchMedicines(String keyword, String pharmacyId) {
        return medicineRepository.searchByNameAndPharmacyId(keyword, pharmacyId);
    }
}
