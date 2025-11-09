package com.RestFullexample.RestApis.controller;
import com.RestFullexample.RestApis.dto.StudentsDto;
import com.RestFullexample.RestApis.dto.createStudentsDto;
import com.RestFullexample.RestApis.service.studentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@Service
@RequiredArgsConstructor
@RequestMapping("/students")
public class Students {

    private final studentService studentService;


    @GetMapping
    public ResponseEntity<List<StudentsDto>> getStudent(){
        return ResponseEntity.ok(studentService.getStudent());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentsDto> getStudentId(@PathVariable Long id){
      return  ResponseEntity.ok(studentService.getStudentById(id));
    }

    @PostMapping
    public ResponseEntity<StudentsDto> createStudent(@RequestBody @Valid createStudentsDto createStudent){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.addStudents(createStudent));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        studentService.deleteStudentById(id);
        return  ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentsDto> updateStudent(@PathVariable Long id ,
                                                     @RequestBody createStudentsDto createStudentsDto ){
        return ResponseEntity.ok(studentService.updateStudent(id , createStudentsDto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StudentsDto> updatePartialStudent(@PathVariable Long id , @RequestBody Map<String, Object> update){
        return ResponseEntity.ok(studentService.updatePartialStudent(id , update));
    }
}
