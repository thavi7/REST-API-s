package com.example.student.service;

import com.example.student.DTO.AddStudentReqDTO;
import com.example.student.DTO.StudentDTO;

import java.util.List;
import java.util.Map;

public interface StudentService {

    List<StudentDTO> getAllStudents();
    StudentDTO getStudentsbyID(Long id);
    StudentDTO CreateStudents(AddStudentReqDTO addStudentReq);
    StudentDTO deleteStudents(Long id);
    StudentDTO updateStudent(Long id,AddStudentReqDTO addStudentReq);

    StudentDTO updatePartialStudent(Long id, Map<String, Object> updates);
}
