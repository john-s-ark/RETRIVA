package com.retriva.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.retriva.project.entity.Login;

public interface LoginRepository extends JpaRepository<Login, Long> {

    Login findByUsername(String username);

}