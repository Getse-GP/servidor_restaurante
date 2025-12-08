package edu.sistema.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import edu.sistema.dto.UsuarioDto;

@FeignClient(name = "SpringSecurityWeb",  url = "http://34.59.44.227:7071")
public interface UsuarioFeign {


	   @GetMapping("/api/usuario/{id}")
	    UsuarioDto obtenerUsuarioPorId(@PathVariable("id") Integer id);

	    @GetMapping("/api/usuario/username/{username}")
	    UsuarioDto obtenerPorUsername(@PathVariable("username") String username);

	    @PostMapping("/api/usuario")
	    UsuarioDto crearUsuario(@RequestBody UsuarioDto dto);

	    @PutMapping("/api/usuario/{id}")
	    UsuarioDto actualizar(@PathVariable("id") Integer id, @RequestBody UsuarioDto dto);

	    @DeleteMapping("/api/usuario/{id}")
	    void eliminarUsuario(@PathVariable("id") Integer id);
	
}
