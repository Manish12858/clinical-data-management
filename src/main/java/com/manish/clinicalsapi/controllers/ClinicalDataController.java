package com.manish.clinicalsapi.controllers;


import com.manish.clinicalsapi.dtos.ClinicalDataRequest;
import com.manish.clinicalsapi.model.ClinicalData;
import com.manish.clinicalsapi.model.Patient;
import com.manish.clinicalsapi.repos.ClinicalDataRepository;
import com.manish.clinicalsapi.repos.PatientRepository;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

import static com.manish.clinicalsapi.util.BMICalculator.calculateBMI;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ClinicalDataController {

    private ClinicalDataRepository clinicalDataRepository;
    private PatientRepository patientRepository;

    ClinicalDataController(ClinicalDataRepository clinicalDataRepository, PatientRepository patientRepository) {
        this.clinicalDataRepository = clinicalDataRepository;
        this.patientRepository = patientRepository;
    }

    @RequestMapping(value="/clinicals", method= RequestMethod.POST)
    public ClinicalData ClinicalDataController(@RequestBody ClinicalDataRequest request) {
       Patient patient = patientRepository.findById((long) request.getPatientId()).get();
       ClinicalData clinicalData = new ClinicalData();
       clinicalData.setComponentName(request.getComponentName());
       clinicalData.setComponentValue(request.getComponentValue());
       clinicalData.setPatient(patient);
       return clinicalDataRepository.save(clinicalData);
    }

    @RequestMapping(value="/clinicals/{patientId}/{componentName}", method= RequestMethod.GET)
    public List<ClinicalData> getClinicalData(@PathVariable("patientId") long patientId,@PathVariable("componentName") String componentName) {
        if(componentName.equals("BMI")){
            componentName = "hw";
        }
        List<ClinicalData> clinicalData = clinicalDataRepository.findByPatientIdAndComponentNameOrderByMeasuredDateTime(patientId,componentName);
        List<ClinicalData> newList = new ArrayList<>();
        for(ClinicalData eachEntry : clinicalData) {
            calculateBMI(eachEntry, newList);
        }
        return clinicalData;
    }



}
