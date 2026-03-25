package hei.school.student.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

public class WelcomeController {
    @GetMapping("/welcome")
    public ResponseEntity<?> welcome(@RequestParam(value = "name", required = false) String name) {
        if (name == null || name.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le nom ne peut pas être vide");
        }
        return ResponseEntity.ok("Welcome " + name);
    }
}
