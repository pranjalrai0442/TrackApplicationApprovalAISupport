package com.pranjal.AISupportService.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pranjal.AISupportService.models.Userdetails;

@Repository
public interface UserRepository extends JpaRepository<Userdetails, String>{

	Userdetails findByUserid(String userid);

}
