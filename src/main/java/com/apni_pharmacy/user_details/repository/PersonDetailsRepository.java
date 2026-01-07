package com.apni_pharmacy.user_details.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.apni_pharmacy.user_details.entity.PersonDetailsEntity;

@Repository
public interface PersonDetailsRepository extends JpaRepository<PersonDetailsEntity, Integer>{

	public Optional<PersonDetailsEntity> getPersonByUsername(String username);
}
