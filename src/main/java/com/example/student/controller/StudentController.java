package com.example.student.controller;

import com.example.student.DTO.AddStudentReqDTO;
import com.example.student.DTO.StudentDTO;
import com.example.student.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    public ResponseEntity<List<StudentDTO>> getStudent(){
        return new ResponseEntity<>(studentService.getAllStudents(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDTO> getStudentbyID(@PathVariable Long id){
        return new ResponseEntity<>(studentService.getStudentsbyID(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<StudentDTO> creatStudents(@RequestBody @Valid AddStudentReqDTO addStudentReq){
        StudentDTO studentDTO = studentService.CreateStudents(addStudentReq);
        return new ResponseEntity<>(studentDTO, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<StudentDTO> deleteStudent(@PathVariable Long id){
        return new ResponseEntity<>(studentService.deleteStudents(id), HttpStatus.NO_CONTENT);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDTO> updateStudent(@PathVariable Long id,@RequestBody @Valid AddStudentReqDTO addStudentReq){
        StudentDTO studentDTO = studentService.updateStudent(id,addStudentReq);
        return new ResponseEntity<>(studentDTO, HttpStatus.CREATED);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StudentDTO> updatePartialStudent(@PathVariable Long id, @RequestBody  Map<String,Object>updates){
        StudentDTO studentDTO = studentService.updatePartialStudent(id,updates);
        return new ResponseEntity<>(studentDTO, HttpStatus.CREATED);
    }

}
