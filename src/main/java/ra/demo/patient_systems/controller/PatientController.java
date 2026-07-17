package ra.demo.patient_systems.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.demo.patient_systems.model.Patient;

@Slf4j
@RestController
@RequestMapping("api/v1/patients")
public class PatientController {
    @PostMapping
    public String addPatient (@RequestBody Patient patient) {
        log.info("Đã nhận bệnh nhân:{}",patient.getName());

        if(patient.getAge() > 120) {
            log.warn("Tuổi bệnh nhân quá cao: {}",patient.getAge());
        }
        return "Thêm bệnh nhân thành công";
    }
}
