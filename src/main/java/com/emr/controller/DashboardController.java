package com.emr.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {
	
	@GetMapping("/contributors")
	public String getContributors()
	{
		return "contributors";
	}

}
