package com.RestFullexample.RestApis.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentsDto {
    private Long id;
    private String name;
    private int age;
    private String email;
}
