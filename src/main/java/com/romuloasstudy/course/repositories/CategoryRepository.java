package com.romuloasstudy.course.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.romuloasstudy.course.entities.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
	
}
