package com.veterinaria.veterinaria.controller;

import com.veterinaria.veterinaria.model.Mascota;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Importante: Esto indica que esta clase responde con DATOS (JSON), no con vistas HTML
@RequestMapping("/api/mascotas") // Cumple con el requisito de URL del PDF
public class MascotaRestController {

    @Autowired
    private com.veterinaria.veterinaria.view.VeterinariaView logica;

    @GetMapping
    public List<Mascota> listarMascotas() {
        return logica.listarMascotas();
    }

    @GetMapping("/{id}")
    public Mascota buscarMascota(@PathVariable Long id) {
        return logica.obtenerMascotaPorId(id);
    }


    @PostMapping
    public Mascota crearMascota(@RequestBody Mascota mascota) {

        logica.guardarMascota(mascota);
        return mascota;
    }

    // 4. Actualizar mascota (PUT /api/mascotas/1)
    @PutMapping("/{id}")
    public Mascota actualizarMascota(@PathVariable Long id, @RequestBody Mascota mascota) {
        Mascota mascotaExistente = logica.obtenerMascotaPorId(id);

        if (mascotaExistente != null) {
            // Actualizamos los datos
            mascotaExistente.setNombre(mascota.getNombre());
            mascotaExistente.setEspecie(mascota.getEspecie());
            mascotaExistente.setEdad(mascota.getEdad());
            mascotaExistente.setPropietario(mascota.getPropietario());

            logica.guardarMascota(mascotaExistente);
            return mascotaExistente;
        }
        return null; // O podría devolver un error 404
    }

    // 5. Eliminar mascota (DELETE /api/mascotas/1)
    @DeleteMapping("/{id}")
    public void eliminarMascota(@PathVariable Long id) {
        logica.eliminarMascota(id);
    }
}