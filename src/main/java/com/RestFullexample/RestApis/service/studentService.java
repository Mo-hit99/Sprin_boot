package com.RestFullexample.RestApis.service;
import com.RestFullexample.RestApis.dto.StudentsDto;
import com.RestFullexample.RestApis.dto.createStudentsDto;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public interface studentService {
    List<StudentsDto> getStudent();
    StudentsDto getStudentById(Long id) ;
    StudentsDto addStudents(createStudentsDto createStudent);

    void deleteStudentById(Long id);

    StudentsDto updateStudent(Long id, createStudentsDto createStudentsDto);

    StudentsDto updatePartialStudent(Long id, Map<String, Object> update);
}
