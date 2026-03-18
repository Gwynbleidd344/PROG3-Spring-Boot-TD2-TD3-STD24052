package hei.school.student.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import hei.school.student.model.Student;

@Service
public class StudentService {
    private List<Student> students = new ArrayList<>();

    public List<Student> addStudents(@RequestBody List<Student> newStudents) {
        this.students.addAll(newStudents);
        return students;
    }
}
