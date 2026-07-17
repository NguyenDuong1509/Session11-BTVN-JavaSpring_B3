package ra.demo.patient_systems.model;

import jakarta.persistence.*;
import lombok.Data;
@Entity
@Table(name ="patients")
@Data
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Integer age;
}
