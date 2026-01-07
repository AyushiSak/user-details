package com.apni_pharmacy.user_details.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.apni_pharmacy.user_details.dto.Person;
import com.apni_pharmacy.user_details.service.PersonService;

@RestController
@RequestMapping("/user")
public class PersonController {
	
	@Autowired
	private PersonService userService;

	@GetMapping("/getUsers/{username}")
	public ResponseEntity<Person> getUserDetails(@PathVariable("username") String username){
		Person userDetails = userService.getUserDetails(username);
		
		if(userDetails != null)
			return new ResponseEntity<Person>(userDetails, HttpStatus.OK);
		else
			return new ResponseEntity<Person>(userDetails, HttpStatus.NOT_FOUND);
	}
	
	@PostMapping("/createUsers")
	public ResponseEntity<String> createUserDetails(@RequestBody Person person) throws Exception{
		userService.createUserDetails(person);
		
		return new ResponseEntity<String>("User Details saved successfully", HttpStatus.OK);
		
	}
	
	@DeleteMapping("/deleteUser/{id}")
	public ResponseEntity<String> deleteUserDetails(@PathVariable("id") Integer id){
		return new ResponseEntity<String>(userService.deleteUserDetails(id), HttpStatus.OK);
	}
}
