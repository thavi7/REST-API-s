package com.example.student.service.impl;

import com.example.student.DTO.AddStudentReqDTO;
import com.example.student.DTO.StudentDTO;
import com.example.student.entity.Student;
import com.example.student.repository.StudentRepo;
import com.example.student.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentServicesImpl implements StudentService {


    private final StudentRepo studentRepo;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDTO> getAllStudents() {
        List<Student> students= studentRepo.findAll();

        List<StudentDTO> studentDTOList= students.stream()
                .map(student ->modelMapper.map(student,StudentDTO.class))
                .toList();

        return studentDTOList;
    }

    @Override
    public StudentDTO getStudentsbyID(Long id) {
        Student student= studentRepo.findById(id).orElseThrow(()->new IllegalArgumentException("Student Id not found"));
        StudentDTO studentDTO = modelMapper.map(student,StudentDTO.class);

        return studentDTO;
    }

    @Override
    public StudentDTO CreateStudents(AddStudentReqDTO addStudentReq) {
        Student newStudent = modelMapper.map(addStudentReq, Student.class);
        Student save = studentRepo.save(newStudent);
        StudentDTO studentDTO = modelMapper.map(save,StudentDTO.class);
        return studentDTO;
    }

    @Override
    public StudentDTO deleteStudents(Long id) {
        Student student= studentRepo.findById(id).orElseThrow(()->new IllegalArgumentException("Student Id not found"));
        studentRepo.delete(student);
        StudentDTO studentDTO = modelMapper.map(student,StudentDTO.class);
        return studentDTO;
    }

    @Override
    public StudentDTO updateStudent(Long id, AddStudentReqDTO addStudentReq) {
        Student student= studentRepo.findById(id).orElseThrow(()->new IllegalArgumentException("Student Id not found"));
//        student.setName(addStudentReq.getName());
//        student.setEmail(addStudentReq.getEmail());
        modelMapper.map(addStudentReq,student);
        Student save = studentRepo.save(student);
        StudentDTO studentDTO = modelMapper.map(save,StudentDTO.class);
        return studentDTO;
    }

    @Override
    public StudentDTO updatePartialStudent(Long id, Map<String, Object> updates) {
        Student student= studentRepo.findById(id).orElseThrow(()->new IllegalArgumentException("Student Id not found"));

        updates.forEach((field,value)->{
            switch (field){
                case "name":
                    student.setName((String) value);
                    break;
                case "email":
                    student.setEmail((String) value);
                    break;
                default: throw new IllegalArgumentException("Filed is not supported");
            }
        });
        Student save = studentRepo.save(student);
        StudentDTO studentDTO = modelMapper.map(save,StudentDTO.class);
        return studentDTO;
    }


}
