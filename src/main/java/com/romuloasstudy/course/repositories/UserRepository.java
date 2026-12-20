package com.romuloasstudy.course.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.romuloasstudy.course.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {
	
}
