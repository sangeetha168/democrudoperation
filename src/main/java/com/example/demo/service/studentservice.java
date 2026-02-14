package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Dto.StudentDto;
import com.example.demo.model.Student;
import com.example.demo.repository.studentrepo;
                         
@Service
//auto wired can be applied can be applicable
public class studentservice {
	
	//dependency injection
	
	//constructor injection
	private final studentrepo repo;
	
	public studentservice(studentrepo repo) {
		super();
		this.repo=repo;
	}
	public void studentsave(StudentDto dto) {
		    Student student = new Student();
	        student.setName(dto.getName());
	        repo.save(student);
	}
	public void editStudent(StudentDto dto, Long id) {
		Student student =repo.findById(id).orElseThrow(() ->new IllegalArgumentException("studennt not found"));
		student.setName(dto.getName());
		repo.save(student);
	}
	public Student getStudentById(Long id) {
		return repo.findById(id).orElse(null);
				
	}
	
	public List<Student> getAllStudents(){
		return repo.findAll();
	}
	public void deletstudent(Long id) {
		repo.deleteById(id);
	}
	
}
