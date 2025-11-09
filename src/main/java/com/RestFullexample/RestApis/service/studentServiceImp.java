package com.RestFullexample.RestApis.service;
import com.RestFullexample.RestApis.dto.StudentsDto;
import com.RestFullexample.RestApis.dto.createStudentsDto;
import com.RestFullexample.RestApis.entity.Istudents;
import com.RestFullexample.RestApis.repository.IrepositryStudent;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class studentServiceImp implements studentService{
 private final IrepositryStudent irepositryStudent;
 private final ModelMapper modelMapper;
    @Override
    public List<StudentsDto> getStudent() {

        List<Istudents> students = irepositryStudent.findAll();

        return students.stream().map(student -> new StudentsDto(student.getId(),student.getName(),student.getAge(),student.getEmail())).toList();
    }

    @Override
    public StudentsDto getStudentById(Long id) {
        Istudents student = irepositryStudent.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No student found with ID: " + id));

        return modelMapper.map(student, StudentsDto.class);
    }

    @Override
    public StudentsDto addStudents(createStudentsDto createStudent) {
        Istudents newStudents = modelMapper.map(createStudent, Istudents.class);
        Istudents students = irepositryStudent.save(newStudents);
        return modelMapper.map(students, StudentsDto.class);

    }

    @Override
    public void deleteStudentById(Long id) {
        if(!irepositryStudent.existsById(id)){
            throw new IllegalArgumentException("Student does not exists by Id : " + id);
        }
        irepositryStudent.deleteById(id);
    }

    @Override
    public StudentsDto updateStudent(Long id, createStudentsDto createStudentsDto) {
        Istudents student = irepositryStudent.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No student found with ID: " + id));

        modelMapper.map(createStudentsDto, student);
        student = irepositryStudent.save(student);

        return modelMapper.map(student , StudentsDto.class);
    }

    @Override
    public StudentsDto updatePartialStudent(Long id, Map<String, Object> updates) {
        Istudents student = irepositryStudent.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No student found with ID: " + id));

        updates.forEach((field, value) -> {
            switch (field) {
                case "name":
                    student.setName((String) value);
                    break;
                case "email":
                    student.setEmail((String) value);
                    break;
                case "age":
                    // Handle type conversion safely
                    if (value instanceof Number) {
                        student.setAge(((Number) value).intValue());
                    } else {
                        throw new IllegalArgumentException("Invalid type for field 'age'");
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Field '" + field + "' is not supported for partial update");
            }
        });

        Istudents updatedStudent = irepositryStudent.save(student);
        return modelMapper.map(updatedStudent, StudentsDto.class);
    }



}
