package com.biblioteca.repository;

import com.biblioteca.model.Libro;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class LibroRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Libro> findAll() {
        String sql = "SELECT * FROM libro";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Libro libro = new Libro();
            libro.setId(rs.getLong("id"));
            libro.setTitulo(rs.getString("titulo"));
            libro.setAutor(rs.getString("autor"));
            libro.setEstado(rs.getString("estado"));
            return libro;
        });
    }
    // Métodos para create, update, delete pueden agregarse aquí
}
