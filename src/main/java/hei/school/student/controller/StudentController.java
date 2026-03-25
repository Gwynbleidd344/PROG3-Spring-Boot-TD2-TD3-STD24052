package hei.school.student.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import hei.school.student.exception.BadRequestException;
import hei.school.student.model.Student;
import hei.school.student.service.StudentService;
import hei.school.student.validator.StudentValidator;

@RestController
public class StudentController {

    private final StudentService studentService = new StudentService();

    @GetMapping("/students")
    public ResponseEntity<Object> getAllStudents(@RequestHeader("Accept") String accept) {
        try {
            if (accept.isBlank()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
            }
            return switch (accept) {
                case "text/plain" -> ResponseEntity.ok(studentService.getAllStudentsNames().toString());
                case "application/json" -> ResponseEntity.ok(studentService.getAllStudentsNames());
                default -> throw new ResponseStatusException(HttpStatus.NOT_IMPLEMENTED, "Format non supporté");
            };
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
        }
    }

    @PostMapping("/students")
    public ResponseEntity<List<Student>> addStudents(@RequestBody(required = false) List<Student> newStudents) {
        try {
            StudentValidator validator = new StudentValidator();
            validator.validate(newStudents);
            studentService.addStudents(newStudents);
            return ResponseEntity.status(HttpStatus.CREATED).body(studentService.getStudents());
        } catch (BadRequestException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        } catch (RuntimeException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
        }
    }
}
