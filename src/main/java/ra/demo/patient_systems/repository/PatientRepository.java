package ra.demo.patient_systems.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.demo.patient_systems.model.Patient;

public interface PatientRepository extends JpaRepository<Patient,Long> {
}
