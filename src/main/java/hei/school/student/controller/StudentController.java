package hei.school.student.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import hei.school.student.model.Student;
import hei.school.student.service.StudentService;

@RestController
public class StudentController {

    private final StudentService studentService = new StudentService();

    @GetMapping("/welcome")
    public String welcome(@RequestParam String name) {
        return "Welcome "+ name;
    }

    @GetMapping("/students")
    public String getStudents() {
        return studentService.getStudents();
    }

    @PostMapping("/students")
    public List<Student> addStudents(@RequestBody List<Student> newStudents) {
        try {
            return studentService.addStudents(newStudents);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
