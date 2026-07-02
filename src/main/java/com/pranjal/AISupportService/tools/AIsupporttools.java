package com.pranjal.AISupportService.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.pranjal.AISupportService.models.ApplicationDetails;
import com.pranjal.AISupportService.models.Userdetails;
import com.pranjal.AISupportService.service.AISubService;

@Component
public class AIsupporttools {

	@Autowired
	AISubService service;
	
	@Tool(description = "Use this tool to response the details of application of provided appid from the database details shouls have all things pendingstatus,postedby,levels all")
	public ApplicationDetails applicationDetails(@ToolParam int appid) {
		System.out.println("tool called");
		return service.appdetails(appid);
	}
	
	@Tool(description = "Use this tool to response the details of user of provided userid from the database ")
	public Userdetails userDetails(@ToolParam String userid) {
		System.out.println("tool called");
		return service.getUserdetails(userid);
	}
	
}
