package com.src;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WelComeController {
	@GetMapping("/hi")
public String getMsg(Model model) {
	model.addAttribute("msg","Welcome to  Web-Mvc");
	int i=10/0;
	return "index";
}
@ExceptionHandler(value=Exception.class)
public String handleException(Exception e) {
	System.out.println(e.getMessage());
	return "index";
}
}
