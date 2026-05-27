package com.example.studentCRUD2.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.studentCRUD2.Service.StudentService;
import com.example.studentCRUD2.Model.Student;

@RestController
public class StudentController {
 @Autowired
 StudentService service;
 
 @GetMapping("/")
 public List<Student> getAllStudents(){
	 return service.getAllStudents();
 }
 
 @GetMapping("/{id}")
 public Optional<Student> getStudentById(@PathVariable("id")long id) {
	 return service.getStudentById(id);
 }
 
 @PostMapping("/")
 public Student addStudent(@RequestBody Student student) {
	 return service.addStudent(student);
 }
 
 @PutMapping("/")
 public Student updateStudent(@RequestBody Student student) {
	 return service.updateStudent(student);
 }
 
 @DeleteMapping("/")
 public Student deleteStudent(@RequestBody Student student) {
	 return service.deleteStudent(student);
 }
}
