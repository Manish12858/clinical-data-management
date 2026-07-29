package com.manish.clinicalsapi.repos;

import com.manish.clinicalsapi.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}
