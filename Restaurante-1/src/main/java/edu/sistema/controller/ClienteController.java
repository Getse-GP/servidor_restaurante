package edu.sistema.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import edu.sistema.dto.ClienteDto;
import edu.sistema.dto.PerfilDto;
import edu.sistema.dto.UsuarioDto;
import edu.sistema.feign.UsuarioFeign;
import edu.sistema.service.ClienteService;
import lombok.AllArgsConstructor;

@CrossOrigin("*")

@AllArgsConstructor
@RestController
@RequestMapping("/api/cliente")
public class ClienteController {

    private final ClienteService clienteService;
    private final UsuarioFeign usuarioFeign;

    @PostMapping
    public ResponseEntity<ClienteDto> crearCliente(@RequestBody ClienteDto clienteDto) {

        UsuarioDto usuarioNuevo = clienteDto.getUsuario();

        // Crear objeto perfil
        PerfilDto perfil = new PerfilDto();
        perfil.setId(1); // Perfil cliente
        usuarioNuevo.setPerfil(perfil);

        usuarioNuevo.setEstatus(1);
        usuarioNuevo.setFechaRegistro(LocalDateTime.now());

        // Crear usuario en el microservicio de usuarios
        UsuarioDto usuarioCreado = usuarioFeign.crearUsuario(usuarioNuevo);

       
        clienteDto.setIdUsuario(usuarioCreado.getId());

        ClienteDto clienteGuardado = clienteService.createCliente(clienteDto);

        // Guardar tambien el usuario completo
        clienteGuardado.setUsuario(usuarioCreado);

        return new ResponseEntity<>(clienteGuardado, HttpStatus.CREATED);
    }
    
    
    @GetMapping("{id}")
    public ResponseEntity<ClienteDto> getClienteById(@PathVariable("id") Integer clienteId) {
        ClienteDto clienteDto = clienteService.getClienteById(clienteId);
        return ResponseEntity.ok(clienteDto);
    }

    @GetMapping
    public ResponseEntity<List<ClienteDto>> getAllClientes() {
        List<ClienteDto> clientes = clienteService.getAllCliente();
        return ResponseEntity.ok(clientes);
    }

    @PutMapping("{id}")
    public ResponseEntity<ClienteDto> updateCliente(
            @PathVariable("id") Integer clienteId,
            @RequestBody ClienteDto updateCliente
    ) {

    	if (updateCliente.getUsuario() != null && updateCliente.getIdUsuario() != null) {
    	    usuarioFeign.actualizar(updateCliente.getIdUsuario(), updateCliente.getUsuario());
    	}


        ClienteDto clienteDto = clienteService.updateCliente(clienteId, updateCliente);
        return ResponseEntity.ok(clienteDto);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteCliente(@PathVariable("id") Integer clienteId) {
        clienteService.deleteCliente(clienteId);
        return ResponseEntity.ok("Cliente eliminado");
    }
    
    @GetMapping("/buscar")
    public ResponseEntity<List<ClienteDto>> buscarClientes(@RequestParam("nombre") String nombre) {
        List<ClienteDto> clientes = clienteService.searchClientesByNombre(nombre);
        return ResponseEntity.ok(clientes);
    }
    
    
    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<ClienteDto> getClienteByUsuarioId(@PathVariable Integer idUsuario) {
        ClienteDto clienteDto = clienteService.getClienteByUsuarioId(idUsuario);
        
        if (clienteDto == null) {
            // Manejo de error si el cliente no existe
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); 
        }
        
        return ResponseEntity.ok(clienteDto);
    }
}

	

