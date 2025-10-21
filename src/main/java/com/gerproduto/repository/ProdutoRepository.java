package com.gerproduto.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gerproduto.entities.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long>{

}
