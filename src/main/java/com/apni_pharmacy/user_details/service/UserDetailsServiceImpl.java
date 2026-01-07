package com.apni_pharmacy.user_details.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.apni_pharmacy.user_details.entity.PersonDetailsEntity;
import com.apni_pharmacy.user_details.repository.PersonDetailsRepository;

@Service
public class UserDetailsServiceImpl implements UserDetailsService{

	@Autowired
	PersonDetailsRepository personRepository;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

		PersonDetailsEntity person = personRepository.getPersonByUsername(username)
	            .orElseThrow(() -> new UsernameNotFoundException("User not found"));
		
		return User.builder().username(person.getUsername()).password(person.getPassword())
				.roles(person.getRoles().toArray(new String[0])).build();
	}

}
