package com.veterinaria.veterinaria.controller;

import com.veterinaria.veterinaria.model.Propietario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/propietarios")
public class PropietarioRestController {

    @Autowired
    private com.veterinaria.veterinaria.view.VeterinariaView logica;

    // GET: Listar todos
    @GetMapping
    public List<Propietario> listar() {
        return logica.listarPropietarios();
    }

    // GET: Buscar por ID
    @GetMapping("/{id}")
    public Propietario buscar(@PathVariable Long id) {
        return logica.obtenerPropietarioPorId(id);
    }

    // POST: Crear
    @PostMapping
    public Propietario crear(@RequestBody Propietario propietario) {
        logica.guardarPropietario(propietario);
        return propietario;
    }

    // PUT: Editar
    @PutMapping("/{id}")
    public Propietario editar(@PathVariable Long id, @RequestBody Propietario prop) {
        Propietario existente = logica.obtenerPropietarioPorId(id);
        if (existente != null) {
            existente.setNombre(prop.getNombre());
            existente.setDocumento(prop.getDocumento());
            existente.setTelefono(prop.getTelefono());
            logica.guardarPropietario(existente);
            return existente;
        }
        return null;
    }

    // DELETE: Eliminar
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        logica.eliminarPropietario(id);
    }
}