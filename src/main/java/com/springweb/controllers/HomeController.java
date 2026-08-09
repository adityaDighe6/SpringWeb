package com.springweb.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.springweb.entities.Alien;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {
	@RequestMapping("/")
	public String home() {
		return "index";
	}
	
	@RequestMapping("add")
	public ModelAndView add(@RequestParam("num1") int num, @RequestParam("num2") int num1, ModelAndView mv) {
		
		//int num1 = Integer.parseInt(req.getParameter("num1"));
		//int num2 = Integer.parseInt(req.getParameter("num2"));
		int result = num + num1;
		//System.out.println(result);
		
		//session.setAttribute("result", result);
		//model.addAttribute("result", result);
		mv.addObject("result", result);
		mv.setViewName("result");
		
		return mv;
	}
	
	@RequestMapping("addAlien")
	public String addAlien(Alien alien) {
		
		//int num1 = Integer.parseInt(req.getParameter("num1"));
		//int num2 = Integer.parseInt(req.getParameter("num2"));
		//int result = num + num1;
		//System.out.println(result);
		
		//session.setAttribute("result", result);
		//model.addAttribute("result", result);
		/*
		 * Alien alien = new Alien();
		 * 
		 * alien.setAid(2716008); alien.setAname("Aditya Mangesh Dighe");
		 * 
		 * mv.addObject("alien", alien); mv.setViewName("result");
		 */
		
		return "result";
	}
}
