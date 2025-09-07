package com.excursion.usuarios.service;

import com.excursion.usuarios.entity.Usuario;
import com.excursion.usuarios.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repo;

    public List<Usuario> listar() {
        return repo.findAll();
    }

    public Usuario obtener(Long id) {
        return repo.findById(id);
    }

    public void guardar(Usuario u) {
        repo.save(u);
    }

    public void actualizar(Usuario u) {
        repo.update(u);
    }

    public void eliminar(Long id) {
        repo.delete(id);
    }
}