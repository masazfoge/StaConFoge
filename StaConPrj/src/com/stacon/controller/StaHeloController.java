package com.stacon.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping(value = "/helo")
public class StaHeloController {

	@RequestMapping(value = "/index")
	@ResponseBody
	public String index() {
		return "<h1>Helo World</h1>";
	}
}