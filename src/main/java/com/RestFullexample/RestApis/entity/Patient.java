package com.RestFullexample.RestApis.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.*;
import java.time.LocalDate;



@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Setter
@Getter

@Table(
        name = "patient_tbl",
        uniqueConstraints = {
                @UniqueConstraint(name = "unique_patient_email", columnNames = {"email"}),
                @UniqueConstraint(name = "unique_patient_name_Bod", columnNames = {"name", "birthDate"}),
        },
        indexes = {
                @Index(name = "idx_patient_BoD",columnList = "birthDate")
        }
)
public class Patient {
    @Id
    @GeneratedValue
    private Long id;

    private String name;
    private LocalDate birthDate;

    @Email
    private String email;
    private String gender;


}
