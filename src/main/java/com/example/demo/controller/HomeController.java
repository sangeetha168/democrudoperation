package com.example.demo.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Dto.StudentDto;
import com.example.demo.model.Student;
import com.example.demo.service.studentservice;

@Controller
public class HomeController {

	
	//constructor injection
    private final studentservice stuserv;

    public HomeController(studentservice stuserv) {
        this.stuserv = stuserv;
    }
    
    //index page to viwe all student data
    
    @GetMapping({"/",""})
    public String viweAllStudent(Model model) {
    	model.addAttribute("students", stuserv.getAllStudents());
    	return "index";
    }
    
    //save the student name

    @GetMapping("/home")
    public String showForm(Model model) {
        model.addAttribute("student", new StudentDto());
        return "home";
    }

    @PostMapping("/home")   
    public String saveStudent(@ModelAttribute("student") StudentDto studentDTO) {
        stuserv.studentsave(studentDTO);
        return "redirect:/"; 
    }
    
    //edit student form 
    @GetMapping("/home/edit-student/{id}")
    public String showeditform(@PathVariable Long id,Model model) {
		Student student = stuserv.getStudentById(id);
		
		StudentDto dto =new StudentDto();
		dto.setId(student.getId());
		dto.setName(student.getName());
		
		model.addAttribute("student",dto);
		return "edit-student";	
}
    
    @PostMapping("home/update/{id}")
    public String updateStudent(@ModelAttribute StudentDto dto, @PathVariable Long id) {
    	
    	stuserv.editStudent(dto, id);
    	return "redirect:/";
    }
    
    @GetMapping("/home/delete/{id}")
    public String deletebyid(@PathVariable Long id) {
    	stuserv.deletstudent(id);
    	return "redirect:/";
    }
}



