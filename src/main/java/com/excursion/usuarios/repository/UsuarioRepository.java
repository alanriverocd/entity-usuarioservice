package com.excursion.usuarios.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.excursion.usuarios.entity.Usuario;

@Repository
public class UsuarioRepository {

    @Autowired
    private JdbcTemplate jdbc;

    public List<Usuario> findAll() {
        String sql = "SELECT * FROM TBL_USUARIO";
        return jdbc.query(sql, (rs, rowNum) -> {
            Usuario u = new Usuario();
            u.setIdUsuario(rs.getLong("ID_USUARIO"));
            u.setNombre(rs.getString("NOMBRE"));
            u.setEmail(rs.getString("EMAIL"));
            u.setContraseña(rs.getString("CONTRASEÑA"));
            u.setTelefono(rs.getString("TELEFONO"));
            u.setFotoUrl(rs.getString("FOTO_URL"));
            u.setTipoRegistro(rs.getString("TIPO_REGISTRO"));
            u.setGoogleId(rs.getString("GOOGLE_ID"));
            u.setFacebookId(rs.getString("FACEBOOK_ID"));
            u.setFechaRegistro(rs.getDate("FECHA_REGISTRO"));
            u.setUltimoAcceso(rs.getDate("ULTIMO_ACCESO"));
            u.setEstado(rs.getString("ESTADO"));
            return u;
        });
    }

    public Usuario findById(Long id) {
        return jdbc.queryForObject(
            "SELECT * FROM TBL_USUARIO WHERE ID_USUARIO = ?",
            new Object[]{id},
            (rs, rowNum) -> {
                Usuario u = new Usuario();
                u.setIdUsuario(rs.getLong("ID_USUARIO"));
                u.setNombre(rs.getString("NOMBRE"));
                u.setEmail(rs.getString("EMAIL"));
                u.setContraseña(rs.getString("CONTRASEÑA"));
                u.setTelefono(rs.getString("TELEFONO"));
                u.setFotoUrl(rs.getString("FOTO_URL"));
                u.setTipoRegistro(rs.getString("TIPO_REGISTRO"));
                u.setGoogleId(rs.getString("GOOGLE_ID"));
                u.setFacebookId(rs.getString("FACEBOOK_ID"));
                u.setFechaRegistro(rs.getDate("FECHA_REGISTRO"));
                u.setUltimoAcceso(rs.getDate("ULTIMO_ACCESO"));
                u.setEstado(rs.getString("ESTADO"));
                return u;
            });
    }

    public int save(Usuario u) {
        return jdbc.update(
            "INSERT INTO TBL_USUARIO (NOMBRE, EMAIL, CONTRASEÑA, TELEFONO, FOTO_URL, TIPO_REGISTRO, GOOGLE_ID, FACEBOOK_ID, FECHA_REGISTRO, ULTIMO_ACCESO, ESTADO) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)",
            u.getNombre(),
            u.getEmail(),
            u.getContraseña(),
            u.getTelefono(),
            u.getFotoUrl(),
            u.getTipoRegistro(),
            u.getGoogleId(),
            u.getFacebookId(),
            u.getFechaRegistro(),
            u.getUltimoAcceso(),
            u.getEstado()
        );
    }

    public int update(Usuario u) {
        return jdbc.update(
            "UPDATE TBL_USUARIO SET NOMBRE=?, EMAIL=?, CONTRASEÑA=?, TELEFONO=? WHERE ID_USUARIO=?",
            u.getNombre(), u.getEmail(), u.getContraseña(), u.getTelefono(), u.getIdUsuario());
    }

    public int delete(Long id) {
        return jdbc.update("DELETE FROM TBL_USUARIO WHERE ID_USUARIO=?", id);
    }
}