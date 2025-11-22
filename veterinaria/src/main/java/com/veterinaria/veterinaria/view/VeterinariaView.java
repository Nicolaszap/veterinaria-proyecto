package com.veterinaria.veterinaria.view;

import com.veterinaria.veterinaria.model.Mascota;
import com.veterinaria.veterinaria.model.Propietario;
import com.veterinaria.veterinaria.repository.MascotaRepository;
import com.veterinaria.veterinaria.repository.PropietarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Esta etiqueta es VITAL para que funcione
public class VeterinariaView {

    @Autowired
    private PropietarioRepository propietarioRepository;

    @Autowired
    private MascotaRepository mascotaRepository;

    // ================= LOGICA PROPIETARIOS =================
    public List<Propietario> listarPropietarios() {
        return propietarioRepository.findAll();
    }

    public void guardarPropietario(Propietario p) {
        propietarioRepository.save(p);
    }

    public void eliminarPropietario(Long id) {
        propietarioRepository.deleteById(id);
    }

    public Propietario obtenerPropietarioPorId(Long id) {
        return propietarioRepository.findById(id).orElse(null);
    }

    // ================= LOGICA MASCOTAS =================
    public List<Mascota> listarMascotas() {
        return mascotaRepository.findAll();
    }

    public void guardarMascota(Mascota m) {
        mascotaRepository.save(m);
    }

    public void eliminarMascota(Long id) {
        mascotaRepository.deleteById(id);
    }

    public Mascota obtenerMascotaPorId(Long id) {
        return mascotaRepository.findById(id).orElse(null);
    }
}