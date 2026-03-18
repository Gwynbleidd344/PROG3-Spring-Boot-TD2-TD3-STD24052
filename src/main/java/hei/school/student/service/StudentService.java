package hei.school.student.service;

import java.util.ArrayList;
import java.util.List;

import javax.print.DocFlavor.STRING;

import org.springframework.stereotype.Service;

import hei.school.student.model.Student;

@Service
public class StudentService {
    private List<Student> students = new ArrayList<>();

    public List<Student> addStudents(List<Student> newStudents) {
        this.students.addAll(newStudents);
        return students;
    }
}
