package com.userregistrationsystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.userregistrationsystem.dto.User;
import com.userregistrationsystem.repository.UserRepository;



@Service
public class UserService
  {
	private final UserRepository userRepository;

	@Autowired
	public UserService(UserRepository userRepository)
	{
	this.userRepository= userRepository;
	}
	
	//Post Mapping
	public User saveUser(User user)
	{
	  return userRepository.save(user);
	}
	
	//Get Mapping
	public List<User> findAllUsers()
	{
		return userRepository.findAll();
	}
	
	//Get Mapping  
	public User findByUserId(Long id)
	{
		Optional<User> user = userRepository.findById(id);
		 return user.orElse(null);
	}
	
	//Put Mapping
	public User updateUser(Long id, User user)
	{
		Optional<User> existingUserOptional=userRepository.findById(id);
				if(!existingUserOptional.isPresent())
				{
					return null;
				}
				  User existingUser=existingUserOptional.get();
			      String email = user.getEmail().trim().toLowerCase();
				  
				  //User userWithSameEmail=userRepository.findByEmail(email);
				 // if(userWithSameEmail != null && userWithSameEmail.getId().equals(id))
			        if (userRepository.existsByEmailAndIdNot(email, id))
			          {
				        throw new IllegalArgumentException("Email already exists for another user");
					  }
				  
				  existingUser.setName(user.getName());
				  existingUser.setAddress(user.getAddress());
				  existingUser.setEmail(user.getEmail());
				  return userRepository.save(existingUser);
				
	}
	
	//Delete Mapping
	public void deleteUser(Long id)
	{
		userRepository.deleteById(id);
	}
	
	
	public boolean isUserExist(User user)
	{
		return userRepository.findByEmail(user.getEmail().trim().toLowerCase()) != null;
	}
	
  }














