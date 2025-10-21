package com.gerproduto.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gerproduto.entities.Estoque;

public interface EstoqueRepository extends JpaRepository<Estoque, Long>{

}
