package hei.school.student.service;

import java.util.ArrayList;
import java.util.List;

import javax.print.DocFlavor.STRING;

import org.springframework.stereotype.Service;

import hei.school.student.model.Student;

@Service
public class StudentService {
    private List<Student> students = new ArrayList<>();

    public String getStudents() {
        return students.stream()
                .map(student -> student.getFirstName()+" "+student.getLastName())
                .reduce((s1, s2) -> s1 + ", " + s2)
                .orElse("No students found");
    }

    public List<Student> addStudents(List<Student> newStudents) {
        this.students.addAll(newStudents);
        return students;
    }
}
