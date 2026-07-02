package com.pranjal.AISupportService.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pranjal.AISupportService.models.ApplicationDetails;

@Repository
public interface ApplicationRepository  extends JpaRepository<ApplicationDetails, Integer>{

	ApplicationDetails findByAppid(int appid);

}
