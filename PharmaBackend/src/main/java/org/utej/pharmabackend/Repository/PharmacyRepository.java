package org.utej.pharmabackend.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import org.utej.pharmabackend.Model.Pharmacy;

import java.util.Optional;

@Repository
public interface PharmacyRepository extends MongoRepository<Pharmacy,String> {

    Optional<Pharmacy> findByEmail(String email);
}
