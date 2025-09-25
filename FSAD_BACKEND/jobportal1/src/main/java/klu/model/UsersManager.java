package klu.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import klu.repository.UsersRepository;

@Service
public class UsersManager {
	
@Autowired
UsersRepository UR;
	  
	public String addUser(Users U) 
	  {
	    
	    UR.save(U);
	    return "User Registered Successfully";
	  }
}
	  

