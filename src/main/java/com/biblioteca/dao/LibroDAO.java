package com.biblioteca.dao;

import com.biblioteca.model.Libro;
import java.sql.*;
import java.util.*;

public class LibroDAO {
    private String jdbcURL = "jdbc:h2:mem:biblioteca";
    private String jdbcUser = "sa";
    private String jdbcPass = "";

    public void save(Libro libro) {
        try (Connection conn = DriverManager.getConnection(jdbcURL, jdbcUser, jdbcPass)) {
            String sql = "INSERT INTO libro (titulo, autor, estado) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, libro.getTitulo());
            stmt.setString(2, libro.getAutor());
            stmt.setString(3, libro.getEstado());
            stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public List<Libro> findAll() {
        List<Libro> libros = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(jdbcURL, jdbcUser, jdbcPass);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM libro")) {
            while (rs.next()) {
                Libro libro = new Libro();
                libro.setId(rs.getLong("id"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setAutor(rs.getString("autor"));
                libro.setEstado(rs.getString("estado"));
                libros.add(libro);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return libros;
    }
}
