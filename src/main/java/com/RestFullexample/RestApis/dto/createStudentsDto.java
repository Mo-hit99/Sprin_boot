package com.RestFullexample.RestApis.dto;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class createStudentsDto {
    private String name;
    private int age;

    @Email
    private String email;
}
