package org.utej.pharmabackend.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;
import org.utej.pharmabackend.Model.Medicine;

import java.util.List;
import java.util.Optional;

@Repository
public interface MedicineRepository extends MongoRepository<Medicine,String> {
    List<Medicine> findByPharmacy_PharmacyId(String pharmacyId);
    @Query("{ 'pharmacy.pharmacyId': ?1, 'name': { $regex: ?0, $options: 'i' } }")
    List<Medicine> searchByNameAndPharmacyId(String keyword, String pharmacyId);
}
