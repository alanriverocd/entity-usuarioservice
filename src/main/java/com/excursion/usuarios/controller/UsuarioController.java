package com.excursion.usuarios.controller;

import com.excursion.usuarios.entity.Usuario;
import com.excursion.usuarios.service.UsuarioService;
import com.excursion.usuarios.model.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService service;

    @GetMapping
    public ApiResponse<List<Usuario>> listar() {
        List<Usuario> lista = service.listar();
        int codigo = 200;
        String mensaje = "Éxito";
        String detalle = "Lista de usuarios consultada";
        return new ApiResponse<>(codigo, mensaje, detalle, lista);
    }

    @GetMapping("/{id}")
    public ApiResponse<Usuario> obtener(@PathVariable Long id) {
        Usuario usuario = service.obtener(id);
        int codigo = (usuario != null) ? 200 : 404;
        String mensaje = (usuario != null) ? "Éxito" : "Usuario no encontrado";
        String detalle = (usuario != null) ? "Usuario consultado" : "Consulta fallida";
        return new ApiResponse<>(codigo, mensaje, detalle, usuario);
    }

    @PostMapping
    public ApiResponse<Void> guardar(@RequestBody Usuario u) {
        service.guardar(u);
        int codigo = 201;
        String mensaje = "Usuario creado exitosamente";
        String detalle = "Usuario creado";
        return new ApiResponse<>(codigo, mensaje, detalle, null);
    }

    @PutMapping("/{id}")
    public ApiResponse<Void> actualizar(@PathVariable Long id, @RequestBody Usuario u) {
        u.setIdUsuario(id);
        service.actualizar(u);
        int codigo = 200;
        String mensaje = "Usuario actualizado exitosamente";
        String detalle = "Usuario actualizado";
        return new ApiResponse<>(codigo, mensaje, detalle, null);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        int codigo = 200;
        String mensaje = "Usuario eliminado exitosamente";
        String detalle = "Usuario eliminado";
        return new ApiResponse<>(codigo, mensaje, detalle, null);
    }
}