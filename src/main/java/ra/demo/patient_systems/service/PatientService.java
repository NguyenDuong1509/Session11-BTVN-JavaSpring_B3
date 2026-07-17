package ra.demo.patient_systems.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ra.demo.patient_systems.model.Patient;
import ra.demo.patient_systems.repository.PatientRepository;

@Service
@RequiredArgsConstructor
@Slf4j
public class PatientService {
    private final PatientRepository patientRepository;

    public Patient addPatient(Patient patient){

        log.info("Đã nhận bệnh nhân: {}", patient.getName());

        if(patient.getAge() > 120){
            log.warn("Tuổi bệnh nhân quá cao: {}", patient.getAge());
        }

        log.trace("Lưu bệnh nhân xuống Database");

        return patientRepository.save(patient);
    }

    public Iterable<Patient> getAllPatients(){

        log.trace("Lấy danh sách bệnh nhân");

        return patientRepository.findAll();
    }
}
