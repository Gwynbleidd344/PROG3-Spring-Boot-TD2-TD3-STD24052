package hei.school.student.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import hei.school.student.model.Student;

@Service
public class StudentService {
    private List<Student> students = new ArrayList<>();

    public List<Student> getStudents() {
        return students;
    }

    public List<String> getAllStudentsNames() {
        return students.stream()
            .map(student -> student.getFirstName() + " " + student.getLastName())
            .toList();
    }

    public void addStudents(List<Student> newStudents) {
        this.students.addAll(newStudents);
    }
}
