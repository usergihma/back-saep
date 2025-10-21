package com.gerproduto.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gerproduto.entities.Login;

public interface LoginRepository extends JpaRepository<Login, Long>{
	
	 Login findByUsername(String username);

}
