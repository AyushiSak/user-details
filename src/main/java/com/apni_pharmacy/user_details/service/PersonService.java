package com.apni_pharmacy.user_details.service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.apni_pharmacy.user_details.dto.Person;
import com.apni_pharmacy.user_details.entity.PersonDetailsEntity;
import com.apni_pharmacy.user_details.repository.PersonDetailsRepository;

@Service
public class PersonService {
	
	@Autowired
	private PersonDetailsRepository personDetailsRepository;
	
	private final ModelMapper modelMapper;

    public PersonService(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

	public void createUserDetails(Person userDetails) throws Exception {
		PasswordEncoder passEncoder = new BCryptPasswordEncoder();
		userDetails.setPassword(passEncoder.encode(userDetails.getPassword()));
		Optional<PersonDetailsEntity> existingPersonDtls = personDetailsRepository.getPersonByUsername(userDetails.getUsername());
		if(existingPersonDtls.isPresent())
			throw new Exception("Username already exist");
		
		PersonDetailsEntity userDtlsEntity = modelMapper.map(userDetails, PersonDetailsEntity.class);
		/*
		 * List<RolesEntity> rolesLst = userDetails.getAuthorities().stream()
		 * .map(authority -> modelMapper.map(authority,
		 * RolesEntity.class)).collect(Collectors.toList());
		 * userDtlsEntity.setAuthorities(rolesLst);
		 */
		personDetailsRepository.save(userDtlsEntity);
	}
	
	@SuppressWarnings("deprecation")
	public Person getUserDetails(String username) {
		PersonDetailsEntity userDtlsEntity = personDetailsRepository.getPersonByUsername(username)
				.orElseThrow(() -> new UsernameNotFoundException("User not found"));
		
		if(userDtlsEntity != null)
			return modelMapper.map(userDtlsEntity, Person.class);	
		else
			return null;
	}
	
	public String deleteUserDetails(int id) {
		personDetailsRepository.deleteById(id);
		return "User Deleted Successfully";
	}
}
