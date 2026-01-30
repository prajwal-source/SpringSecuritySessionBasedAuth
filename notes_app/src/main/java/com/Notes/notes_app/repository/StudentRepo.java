package com.Notes.notes_app.repository;

<<<<<<< HEAD
import com.Notes.notes_app.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

=======
import com.Notes.notes_app.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


>>>>>>> 8366317726ffccdbd021c1a3dd0c9def48215fb0
@Repository
public interface StudentRepo extends JpaRepository<Student,Integer> {
}
