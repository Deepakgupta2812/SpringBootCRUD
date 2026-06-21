package com.Student_Management_System.Project1.StudentController;

import com.Student_Management_System.Project1.StudentRepo.StudentRepo;
import com.Student_Management_System.Project1.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    StudentRepo repo;

    @GetMapping("/student")
    public List<Student> getAllStudents(){
    List<Student> list=  repo.findAll();
    return list;
    }

    @GetMapping("/student/{id}")
    public Student getStudentById(@PathVariable int id){
        return repo.findById(id).get();
    }
@PostMapping("/create")
    public void createStudent(@RequestBody Student student){
    repo.save(student);
    }
@DeleteMapping("/delete/{id}")
    public void deleteStudentById(@PathVariable int id){
        repo.deleteById(id);
    }
}
