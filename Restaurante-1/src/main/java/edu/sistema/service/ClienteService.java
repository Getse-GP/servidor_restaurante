package edu.sistema.service;

import java.util.List;

import edu.sistema.dto.ClienteDto;

public interface ClienteService {
	//Agregar
	ClienteDto createCliente (ClienteDto clienteDto);
	
	//buscar por Id
	ClienteDto getClienteById (Integer clienteId);
	
	//Obtener todos los clientes
	List<ClienteDto> getAllCliente();
	
	//Construir REST API Update cliente
	ClienteDto updateCliente(Integer clienteId, ClienteDto updateCliente);
	
	//Construir DELETE REST API Cliente
	void deleteCliente(Integer clienteId);
	
	//Buscar clientes por nombre o letra
	List<ClienteDto> searchClientesByNombre(String nombre);

//Buscar cliente por usuario
	ClienteDto getClienteByUsuarioId(Integer idUsuario);

}
