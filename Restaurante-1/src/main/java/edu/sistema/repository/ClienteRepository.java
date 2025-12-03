package edu.sistema.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.sistema.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Integer>{

	Cliente findByIdUsuario(Integer idUsuario);
	
}
