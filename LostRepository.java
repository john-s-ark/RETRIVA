package com.retriva.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.retriva.project.entity.Lost;

@Repository
public interface LostRepository
        extends JpaRepository<Lost, Long> {
	
}