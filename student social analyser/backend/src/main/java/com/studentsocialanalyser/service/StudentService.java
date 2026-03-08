package com.studentsocialanalyser.service;

import com.studentsocialanalyser.dto.CreateStudentRequest;
import com.studentsocialanalyser.dto.StudentResponse;
import com.studentsocialanalyser.entity.Student;
import com.studentsocialanalyser.repository.StudentRepository;
import java.util.List;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.http.HttpStatus.CONFLICT;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final PasswordEncoder passwordEncoder;

    public StudentService(StudentRepository studentRepository, PasswordEncoder passwordEncoder) {
        this.studentRepository = studentRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<StudentResponse> getAllStudents() {
        return studentRepository.findAll().stream()
                .map(s -> new StudentResponse(s.getId(), s.getName(), s.getEmail(), s.getRole()))
                .toList();
    }

    public StudentResponse getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Student not found"));
        return new StudentResponse(student.getId(), student.getName(), student.getEmail(), student.getRole());
    }

    public StudentResponse createStudent(CreateStudentRequest request) {
        if (studentRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new ResponseStatusException(CONFLICT, "Email already exists");
        }

        Student student = new Student();
        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        student.setRole(request.getRole());

        Student saved = studentRepository.save(student);
        return new StudentResponse(saved.getId(), saved.getName(), saved.getEmail(), saved.getRole());
    }
}
