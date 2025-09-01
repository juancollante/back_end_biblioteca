package com.biblioteca.repository;

import com.biblioteca.model.Prestamo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class PrestamoRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Prestamo> findAll() {
        String sql = "SELECT * FROM prestamo";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Prestamo prestamo = new Prestamo();
            prestamo.setId(rs.getLong("id"));
            prestamo.setLibroId(rs.getLong("libro_id"));
            prestamo.setUsuarioId(rs.getLong("usuario_id"));
            prestamo.setFechaPrestamo(rs.getDate("fecha_prestamo").toLocalDate());
            prestamo.setFechaDevolucion(rs.getDate("fecha_devolucion").toLocalDate());
            return prestamo;
        });
    }
    // Métodos para create, update, delete pueden agregarse aquí
}
