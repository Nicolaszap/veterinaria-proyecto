package com.veterinaria.veterinaria.controller;

import com.veterinaria.veterinaria.model.Mascota;
import com.veterinaria.veterinaria.model.Propietario;
import com.veterinaria.veterinaria.view.VeterinariaView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class WebController {

    @Autowired
    private VeterinariaView logica; // Aquí inyectamos tu clase VeterinariaView

    @GetMapping("/")
    public String inicio() {
        return "index";
    }

    // --- PROPIETARIOS ---
    @GetMapping("/propietarios")
    public String listarPropietarios(Model model) {
        model.addAttribute("listaPropietarios", logica.listarPropietarios());
        return "propietarios"; // Nombre del archivo HTML
    }

    @GetMapping("/propietarios/crear")
    public String formPropietario(Model model) {
        model.addAttribute("propietario", new Propietario());
        return "form_propietario"; // Nombre del archivo HTML
    }

    @PostMapping("/propietarios/guardar")
    public String guardarPropietario(@ModelAttribute Propietario propietario) {
        logica.guardarPropietario(propietario);
        return "redirect:/propietarios";
    }

    @GetMapping("/propietarios/eliminar/{id}")
    public String eliminarPropietario(@PathVariable Long id) {
        logica.eliminarPropietario(id);
        return "redirect:/propietarios";
    }

    // --- MASCOTAS ---
    @GetMapping("/mascotas")
    public String listarMascotas(Model model) {
        model.addAttribute("listaMascotas", logica.listarMascotas());
        return "mascotas"; // Nombre del archivo HTML
    }

    @GetMapping("/mascotas/crear")
    public String formMascota(Model model) {
        model.addAttribute("mascota", new Mascota());
        // Usamos tu vista para cargar la lista de dueños
        model.addAttribute("listaPropietarios", logica.listarPropietarios());
        return "form_mascota"; // Nombre del archivo HTML
    }

    @PostMapping("/mascotas/guardar")
    public String guardarMascota(@ModelAttribute Mascota mascota) {
        logica.guardarMascota(mascota);
        return "redirect:/mascotas";
    }

    @GetMapping("/mascotas/eliminar/{id}")
    public String eliminarMascota(@PathVariable Long id) {
        logica.eliminarMascota(id);
        return "redirect:/mascotas";
    }
}