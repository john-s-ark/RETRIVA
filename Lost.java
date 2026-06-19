package com.retriva.project.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="lost_items")
public class Lost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String itemName;
    private String category;
    private String description;
    private String location;
    private LocalDateTime lostDate;
    private String contact;
    private String image;
    private String status;
	public void setStatus(String string) {
		// TODO Auto-generated method stub
		
	}

    // getters setters
}
