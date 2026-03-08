package com.studentsocialanalyser.service;

import com.studentsocialanalyser.dto.LoginResponse;
import com.studentsocialanalyser.entity.Student;
import com.studentsocialanalyser.repository.StudentRepository;
import com.studentsocialanalyser.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.http.HttpStatus.UNAUTHORIZED;

@Service
public class AuthService {

    private final StudentRepository studentRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(StudentRepository studentRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.studentRepository = studentRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public LoginResponse authenticate(String email, String password) {
        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(UNAUTHORIZED, "Invalid email or password"));

        boolean matches = student.getPasswordHash().startsWith("$2")
                ? passwordEncoder.matches(password, student.getPasswordHash())
                : student.getPasswordHash().equals(password);

        if (!matches) {
            throw new ResponseStatusException(UNAUTHORIZED, "Invalid email or password");
        }

        String token = jwtService.generateToken(student.getEmail(), student.getRole().name());
        return new LoginResponse(student.getId(), student.getName(), student.getEmail(), student.getRole(), token);
    }
}
