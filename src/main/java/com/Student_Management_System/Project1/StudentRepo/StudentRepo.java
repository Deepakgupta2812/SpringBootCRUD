package com.Student_Management_System.Project1.StudentRepo;

import com.Student_Management_System.Project1.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student, Integer> {
}
