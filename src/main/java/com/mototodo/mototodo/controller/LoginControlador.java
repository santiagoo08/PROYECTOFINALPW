package com.mototodo.mototodo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class LoginControlador {
	 /**
     * Muestra el formulario de inicio de sesión.
     */
	@GetMapping("/login")
	public String mostrarlogin(){
		return "login";
		
		
	}


		
	
}
