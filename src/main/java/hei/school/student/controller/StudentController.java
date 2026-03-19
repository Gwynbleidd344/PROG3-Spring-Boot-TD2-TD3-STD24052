package hei.school.student.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import hei.school.student.model.Student;
import hei.school.student.service.StudentService;

@RestController
public class StudentController {

    private final StudentService studentService = new StudentService();

    @GetMapping("/welcome")
    public ResponseEntity<?> welcome(@RequestParam("name") String name) {
        if (name.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le nom ne peut pas être vide");
        }
        return ResponseEntity.ok("Welcome " + name);
    }

    @GetMapping("/students")
    public String getAllStudents(@RequestHeader("Accept") String accept) {
        if (accept.equals("text/plain")) {
            return studentService.getAllStudentsNames();
        }
        throw new ResponseStatusException(HttpStatus.UNSUPPORTED_MEDIA_TYPE, "Format non supporté");
    }

    @PostMapping("/students")
    public ResponseEntity<List<Student>> addStudents(@RequestBody List<Student> newStudents) {
        try {
            studentService.addStudents(newStudents);
            return ResponseEntity.status(HttpStatus.CREATED).body(studentService.getStudents());
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
        }
    }
}
