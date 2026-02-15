package com.season.controller;

import java.util.Map;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.season.model.seasonInfo;
import com.season.service.ISeasonFinderService;

@Controller
public class SeasonFinderController {

	@Autowired
	private ISeasonFinderService service;
	
	@GetMapping("/home")
	public String showSeason(
	        @RequestParam(defaultValue = "India") String country,
	        Map<String, Object> map) {

	    seasonInfo info = service.findSeason(country);

	    map.put("season", info);
	    map.put("country", country);

	    return "home";
	}



}
