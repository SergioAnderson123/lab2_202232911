package org.example.lab2_20223291.controller;


import org.example.lab2_20223291.entity.mascota;
import org.example.lab2_20223291.repository.MascotaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/mascota")
public class MascotaController {

    final MascotaController mascotaController;

    public MascotaController(MascotaController mascotaController) {
        this.mascotaController = mascotaController;
    }

    // Listar Mascota
    @GetMapping(value = {"/list", ""})
    public String listarMascotas(Model model) {

        List<mascota> lista = mascotaController.findAll();
        model.addAttribute("mascotaList", lista);

        return "mascota/listarMascotas";

    }

    @GetMapping("/new")
    public String nuevoMascota(Model model) {
        return "mascota/new";
    }

    @PostMapping("/save")
    public String guardarNuevoMascota(Mascota mascota) {
        MascotaRepository.save(mascota);
        return "redirect:/mascota/list";
    }

    @GetMapping("/edit")
    public String editarMascota(Model model,
                                      @RequestParam("id") int id) {

        Optional<mascota> optShipper = MascotaRepository.findById(id);

        if (optShipper.isPresent()) {
            Mascota mascota = optMascota.get();
            model.addAttribute("mascota", mascota);
            return "mascota/edit";
        } else {
            return "redirect:/mascota/list";
        }
    }


}
