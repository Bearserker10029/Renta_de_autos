package com.example.rentadeautos.controller;

import com.example.rentadeautos.model.Auto;
import com.example.rentadeautos.repository.AutoRepository;
import com.example.rentadeautos.repository.SedeRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/auto")
public class AutoController {
    final AutoRepository autoRepository;
    final SedeRepository sedeRepository;
    public AutoController(AutoRepository autoRepository, SedeRepository sedeRepository) {
        this.autoRepository = autoRepository;
        this.sedeRepository = sedeRepository;
    }

    @GetMapping(value = {"/list", ""})
    public String listarTransportistas(Model model) {

        List<Auto> lista = autoRepository.findAll();
        model.addAttribute("listaautos", lista);

        return "ListaAuto";
    }

    @GetMapping("/new")
    public String nuevoAutoFrm(Model model) {
        model.addAttribute("auto", new Auto());
        model.addAttribute("sedes", sedeRepository.findAll());
        return "NuevoAuto";
    }

    @PostMapping("/save")
    public String guardarNuevoAuto(@ModelAttribute("auto") Auto auto) {
        autoRepository.save(auto);
        return "redirect:/auto";
    }
}
