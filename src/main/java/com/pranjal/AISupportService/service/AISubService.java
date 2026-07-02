package com.pranjal.AISupportService.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pranjal.AISupportService.models.ApplicationDetails;
import com.pranjal.AISupportService.models.Userdetails;
import com.pranjal.AISupportService.repositories.ApplicationRepository;
import com.pranjal.AISupportService.repositories.UserRepository;

@Service
public class AISubService {

	
 @Autowired ApplicationRepository applicationRepository;
	 
	 @Autowired UserRepository userRepository;
	
	
	public ApplicationDetails appdetails(int appid) {
		// TODO Auto-generated method stub
		
		 ApplicationDetails application = applicationRepository.findByAppid(appid);
		 if (application == null) {
		        throw new RuntimeException("Application not found");
		    }
		return application;
		
	    //return details;
		//return null;
	}

	public Userdetails getUserdetails(String userid) {
		
		return userRepository.findByUserid(userid);
		
	}
	
}
