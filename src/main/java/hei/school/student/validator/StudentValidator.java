package hei.school.student.validator;

import java.util.List;

import org.springframework.stereotype.Component;

import hei.school.student.exception.BadRequestException;
import hei.school.student.model.Student;

@Component
public class StudentValidator {
    public void validate(List<Student> students) {
        if (students == null || students.isEmpty()) {
            throw new BadRequestException("La liste des étudiants ne peut pas être vide");
        }
        for (Student student : students) {
            if (student.getReference() == null || student.getReference().isBlank()) {
                throw new BadRequestException("La référence de l'étudiant ne peut pas être vide");
            } else if (student.getFirstName() == null || student.getFirstName().isBlank()) {
                throw new BadRequestException("Le prénom de l'étudiant ne peut pas être vide");
            } else if (student.getLastName() == null || student.getLastName().isBlank()) {
                throw new BadRequestException("Le nom de l'étudiant ne peut pas être vide");
            }
        }
    }
}
