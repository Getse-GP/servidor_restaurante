package edu.sistema.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import edu.sistema.dto.ClienteDto;
import edu.sistema.dto.UsuarioDto;
import edu.sistema.entity.Cliente;
import edu.sistema.feign.UsuarioFeign;
import edu.sistema.mapper.ClienteMapper;
import edu.sistema.repository.ClienteRepository;
import edu.sistema.service.ClienteService;
import lombok.AllArgsConstructor;


@Service
@AllArgsConstructor
public class ClienteServiceImpl implements ClienteService{
	

    private final ClienteRepository clienteRepository;
    private final UsuarioFeign usuarioFeign;

    @Override
    public ClienteDto createCliente(ClienteDto clienteDto) {

        Cliente cliente = ClienteMapper.mapToCliente(clienteDto);
        Cliente savedCliente = clienteRepository.save(cliente);

        UsuarioDto usuarioDto = null;
        if (savedCliente.getIdUsuario() != null) {
            usuarioDto = usuarioFeign.obtenerUsuarioPorId(savedCliente.getIdUsuario());
        }

        return ClienteMapper.mapToClienteDto(savedCliente, usuarioDto);
    }

    @Override
    public ClienteDto getClienteById(Integer clienteId) {
        Cliente cliente = clienteRepository.findById(clienteId).orElse(null);
        if (cliente == null) return null;

        UsuarioDto usuarioDto = null;
        if (cliente.getIdUsuario() != null) {
            usuarioDto = usuarioFeign.obtenerUsuarioPorId(cliente.getIdUsuario());
        }

        return ClienteMapper.mapToClienteDto(cliente, usuarioDto);
    }

    @Override
    public List<ClienteDto> getAllCliente() {
        return clienteRepository.findAll().stream()
                .map(cliente -> {
                    UsuarioDto usuarioDto = null;
                    if (cliente.getIdUsuario() != null) {
                        usuarioDto = usuarioFeign.obtenerUsuarioPorId(cliente.getIdUsuario());
                    }
                    return ClienteMapper.mapToClienteDto(cliente, usuarioDto);
                })
                .collect(Collectors.toList());
    }

    @Override
    public ClienteDto updateCliente(Integer clienteId, ClienteDto updateCliente) {

        Cliente cliente = clienteRepository.findById(clienteId).orElse(null);
        if (cliente == null) return null;

        cliente.setNombreCliente(updateCliente.getNombreCliente());
        cliente.setTelefono(updateCliente.getTelefono());
        cliente.setCorreo(updateCliente.getCorreo());
        cliente.setIdUsuario(updateCliente.getIdUsuario());

        Cliente updated = clienteRepository.save(cliente);

        UsuarioDto usuarioDto = null;
        if (updated.getIdUsuario() != null) {
            usuarioDto = usuarioFeign.obtenerUsuarioPorId(updated.getIdUsuario());
        }

        return ClienteMapper.mapToClienteDto(updated, usuarioDto);
    }

    @Override
    public void deleteCliente(Integer clienteId) {
        clienteRepository.deleteById(clienteId);
    }
    
    @Override
    public List<ClienteDto> searchClientesByNombre(String nombre) {

        List<Cliente> clientes = clienteRepository.findAll();

        List<Cliente> filtrados = clientes.stream()
                .filter(c -> c.getNombreCliente() != null &&
                             c.getNombreCliente().toLowerCase()
                             .contains(nombre.toLowerCase()))
                .collect(Collectors.toList());

        // Convertir a DTO incluyendo el usuario con Feign
        return filtrados.stream()
                .map(cliente -> {
                    UsuarioDto usuarioDto = null;
                    if (cliente.getIdUsuario() != null) {
                        usuarioDto = usuarioFeign.obtenerUsuarioPorId(cliente.getIdUsuario());
                    }
                    return ClienteMapper.mapToClienteDto(cliente, usuarioDto);
                })
                .collect(Collectors.toList());
    }
    
    @Override
    public ClienteDto getClienteByUsuarioId(Integer idUsuario) {
        // buscar el cliente por el ID de Usuario
        Cliente cliente = clienteRepository.findByIdUsuario(idUsuario);
        if (cliente == null) {
            return null; 
        }
        //Cargar el DTO de Usuario desde el microservicio
        UsuarioDto usuarioDto = null;
        if (cliente.getIdUsuario() != null) {
            usuarioDto = usuarioFeign.obtenerUsuarioPorId(cliente.getIdUsuario());
        }
        // Mapear y retornar
        return ClienteMapper.mapToClienteDto(cliente, usuarioDto);
    }
    
    
    
    
}
