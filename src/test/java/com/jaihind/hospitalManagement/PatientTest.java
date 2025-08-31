package com.jaihind.hospitalManagement;

import com.jaihind.hospitalManagement.dto.BloodGroupCountResponseEntity;
import com.jaihind.hospitalManagement.entity.Patient;
import com.jaihind.hospitalManagement.repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.List;

//@SpringBootTest
public class PatientTest {

    @Autowired
    private PatientRepository patientRepository;


   // @Test
    public void testTransactionMethod() {
//        List<BloodGroupCountResponseEntity> bloodGroupList = patientRepository.countEachBloodGroupType();
//        for(BloodGroupCountResponseEntity bloodGroupCountResponse:bloodGroupList) {
//            System.out.println(bloodGroupCountResponse);
//        }

//        Page<Patient> patientList = patientRepository.findAllPatients(PageRequest.of(1, 2, Sort.by("name")));
//
//        for(Patient patient: patientList) {
//            System.out.println(patient);
//        }
    }


}
