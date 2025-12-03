package edu.sistema.mapper;

import edu.sistema.dto.ClienteDto;
import edu.sistema.dto.UsuarioDto;
import edu.sistema.entity.Cliente;

public class ClienteMapper {

	 public static Cliente mapToCliente(ClienteDto dto) {
	        Cliente cliente = new Cliente();
	        cliente.setIdcliente(dto.getIdcliente());
	        cliente.setNombreCliente(dto.getNombreCliente());
	        cliente.setTelefono(dto.getTelefono());
	        cliente.setCorreo(dto.getCorreo());
	        cliente.setIdUsuario(dto.getIdUsuario());
	        return cliente;
	    }

	    public static ClienteDto mapToClienteDto(Cliente cliente, UsuarioDto usuarioDto) {
	        ClienteDto dto = new ClienteDto();
	        dto.setIdcliente(cliente.getIdcliente());
	        dto.setNombreCliente(cliente.getNombreCliente());
	        dto.setTelefono(cliente.getTelefono());
	        dto.setCorreo(cliente.getCorreo());
	        dto.setIdUsuario(cliente.getIdUsuario());
	        dto.setUsuario(usuarioDto);
	        return dto;
	    }
	
}
