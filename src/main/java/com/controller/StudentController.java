package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.bean.StudentBean;


@Controller
public class StudentController {

	@GetMapping("/studentReg")
	public String studentReg() {
	    return "studentReg";
	}

	@PostMapping("/registerStu")
	public String registerStu(@Validated StudentBean studentBean,
	                          BindingResult result,
	                          Model model) {

	    if(result.hasErrors()) {
	        model.addAttribute("result", result);
	        return "studentReg";
	    }

	    return "Login";
	}
}	