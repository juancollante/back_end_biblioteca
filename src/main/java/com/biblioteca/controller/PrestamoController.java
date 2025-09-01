package com.biblioteca.controller;

import com.biblioteca.model.Prestamo;
import com.biblioteca.repository.PrestamoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {
    @Autowired
    private PrestamoRepository prestamoRepository;

    @GetMapping
    public List<Prestamo> getPrestamos() {
        return prestamoRepository.findAll();
    }
    // Otros endpoints para crear, actualizar, eliminar pueden agregarse aquí
}
