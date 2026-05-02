package com.userregistrationsystem.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.userregistrationsystem.dto.User;
import com.userregistrationsystem.service.UserService;


@RestController
@RequestMapping("/api/user")
public class UserRegistrationController  
{

	public final UserService userService;
	
	@Autowired
	public UserRegistrationController(UserService userService )
	{
		this.userService=userService;
	}
	
	@PostMapping("/")
	public ResponseEntity<User> saveUser(@RequestBody User user )
	{
		if(userService.isUserExist(user))
		{
			return new ResponseEntity<>(HttpStatus.CONFLICT);
		}
		try
		{
		User savedUser=userService.saveUser(user);
		return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
		}
		catch(Exception e)
		{
			return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/")
	public ResponseEntity<List<User>> findAllUsers()
	{
		List<User> users= userService.findAllUsers();
		if(users.isEmpty())
		{
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}
		return new ResponseEntity<>(users, HttpStatus.OK);
	}
		
	@GetMapping("/{id}")
	public ResponseEntity<User> findByUserId(@PathVariable Long id)
	{
		User user=userService.findByUserId(id);
		if(user==null)
		{
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<>(user, HttpStatus.OK);
	}
		
	@PutMapping("/{id}")
	public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user)
	{
		try
		{
			 User updatedUser=userService.updateUser(id, user);
			 if(updatedUser==null)
			 {
		         return new ResponseEntity<>(HttpStatus.NOT_FOUND); 
			 }
		     return new ResponseEntity<>(updatedUser, HttpStatus.OK);
		}
		catch(IllegalArgumentException e )
		{
	        return new ResponseEntity<>(HttpStatus.CONFLICT);
		}
		catch(Exception e)
		{
	        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
		
	@DeleteMapping("/{id}")
	public ResponseEntity<HttpStatus> deleteUser(@PathVariable Long id)
	{
		try 
		{
		userService.deleteUser(id);
		return new ResponseEntity<>(HttpStatus.OK);
		}
		catch(Exception e)
		{
		return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
		
}
