package com.example.rentadeautos.controller;

import com.example.rentadeautos.model.Sede;
import com.example.rentadeautos.repository.SedeRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
@Controller
@RequestMapping("/sede")
public class SedeController {
    final SedeRepository sedeRepository;
    public SedeController(SedeRepository sedeRepository) {
        this.sedeRepository = sedeRepository;
    }

    @GetMapping(value = {"/list", ""})
    public String listarTransportistas(Model model) {

        List<Sede> lista = sedeRepository.findAll();
        model.addAttribute("sedeList", lista);

        return "ListaSede";
    }

    @GetMapping("/new")
    public String nuevosedeFrm(Model model) {
        model.addAttribute("sede", new Sede());
        return "NuevaSede";
    }

    @PostMapping("/save")
    public String guardarNuevosede(@ModelAttribute("sede") Sede sede) {
        sedeRepository.save(sede);
        return "redirect:/sede";
    }
}
