package com.example.studentCRUD2.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import com.example.studentCRUD2.Model.Student;
import com.example.studentCRUD2.Repository.StudentRepository;

@Service
public class StudentService {

	@Autowired
	StudentRepository repository;
	
	@Cacheable(value="studentList")
	public List<Student> getAllStudents(){
		return repository.findAll();
	}
	
	@Cacheable(value="studentById",key="#id")
	public Optional<Student> getStudentById(Long id) {
		return repository.findById(id);
	}
	
	@CacheEvict(value="studentList", allEntries = true)
	public Student addStudent(Student student) {
		return repository.save(student);
	}
	
	@CachePut(value="studentById", key="#student.id")
	@CacheEvict(value="studentList",allEntries = true)
	public Student updateStudent(Student student) {
		return repository.save(student);
	}
	
	@Caching(
			evict= {@CacheEvict(value = "studentList",allEntries = true),
					@CacheEvict(value="studentById", key ="#student.id")}
			)
	public Student deleteStudent(Student student) {
		repository.delete(student);
		return student;
	}
}
