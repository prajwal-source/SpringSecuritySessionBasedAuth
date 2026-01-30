package com.Notes.notes_app.controller;

<<<<<<< HEAD
import com.Notes.notes_app.model.Student;
import com.Notes.notes_app.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
=======
import com.Notes.notes_app.models.Student;
import com.Notes.notes_app.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
>>>>>>> 8366317726ffccdbd021c1a3dd0c9def48215fb0
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentController {
<<<<<<< HEAD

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
=======
    @Autowired
    private StudentRepo repo;
    @PostMapping("/student")
    public Student save(@RequestBody Student student) {
         repo.save(student);
         return student;
    }

    @GetMapping("/student")
    public List<Student> getAll() {
        return repo.findAll();
>>>>>>> 8366317726ffccdbd021c1a3dd0c9def48215fb0
    }
}
