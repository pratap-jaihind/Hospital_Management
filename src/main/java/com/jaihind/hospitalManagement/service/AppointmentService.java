package com.jaihind.hospitalManagement.service;


import com.jaihind.hospitalManagement.entity.Appointment;
import com.jaihind.hospitalManagement.entity.Doctor;
import com.jaihind.hospitalManagement.entity.Patient;
import com.jaihind.hospitalManagement.repository.AppointmentRepository;
import com.jaihind.hospitalManagement.repository.DoctorRepository;
import com.jaihind.hospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    @Transactional
    public Appointment createNewAppointment(Appointment appointment , Long doctorId , Long patientId){
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        Patient patient = patientRepository.findById(patientId).orElseThrow();

        if(appointment.getId() != null) throw new IllegalArgumentException();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        patient.getAppointments().add(appointment);

        return appointmentRepository.save(appointment);

    }


}
