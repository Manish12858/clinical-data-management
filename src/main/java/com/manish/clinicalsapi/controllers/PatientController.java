package com.manish.clinicalsapi.controllers;


import com.manish.clinicalsapi.model.ClinicalData;
import com.manish.clinicalsapi.model.Patient;
import com.manish.clinicalsapi.repos.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

import static com.manish.clinicalsapi.util.BMICalculator.calculateBMI;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class PatientController {

    private PatientRepository repository;
    Map<String,String> filters = new HashMap<>();

    @Autowired
    public PatientController(PatientRepository repository) {
        this.repository = repository;
    }

    @RequestMapping(value="/patients", method= RequestMethod.GET)
    public List<Patient> getPatients() {
        return repository.findAll();
    }

    @RequestMapping(value="/patient/{id}", method= RequestMethod.GET)
    public Patient getRepository(@PathVariable("id") Long id) {
        return repository.findById(id).get();
    }

    @RequestMapping(value="/patients", method= RequestMethod.POST)
    public Patient savePatient(@RequestBody Patient patient) {
        return repository.save(patient);
    }

    @RequestMapping(value="/patients/analyze/{id}", method= RequestMethod.GET)
    public Patient analyze(@PathVariable("id") long id){

        Patient patient = repository.findById(id).get();
        List<ClinicalData> clinicalData = patient.getClinicalData();

        Map<String,String> filters = new HashMap<>();  //  move inside method
        List<ClinicalData> newList = new ArrayList<>();

        for(ClinicalData eachEntry : clinicalData) {

            if (!filters.containsKey(eachEntry.getComponentName())) {
                filters.put(eachEntry.getComponentName(), null);
                newList.add(eachEntry);
            }

            calculateBMI(eachEntry, newList);
        }

        patient.setClinicalData(newList);  //  replace list
        return patient;
    }




}
