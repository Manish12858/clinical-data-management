package com.manish.clinicalsapi.repos;

import com.manish.clinicalsapi.model.ClinicalData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClinicalDataRepository extends JpaRepository<ClinicalData, Integer> {

    List<ClinicalData> findByPatientIdAndComponentNameOrderByMeasuredDateTime(long patientId, String componentName);
}
