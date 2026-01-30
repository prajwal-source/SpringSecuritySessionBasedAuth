package com.Notes.notes_app.controller;

import com.Notes.notes_app.model.Student;
import com.Notes.notes_app.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentController {

    @Autowired
    private StudentRepo repo;

    @PostMapping("/students")
    public ResponseEntity<Student> addStudent(@RequestBody Student student){
        Student saved = repo.save(student);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/students")
    public ResponseEntity<List<Student>> getAllStudent(){
        return ResponseEntity.ok(repo.findAll());
    }
}
