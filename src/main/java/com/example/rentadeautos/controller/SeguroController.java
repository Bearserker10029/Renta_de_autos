package com.example.rentadeautos.controller;

import com.example.rentadeautos.model.Seguro;
import com.example.rentadeautos.repository.SeguroRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/seguro")
public class SeguroController {
    final SeguroRepository seguroRepository;
    public SeguroController(SeguroRepository seguroRepository) {
        this.seguroRepository = seguroRepository;
    }
    @GetMapping(value = {"/list", ""})
    public String listarSeguros(Model model) {

        List<Seguro> lista = seguroRepository.findAll();
        model.addAttribute("seguroList", lista);

        return "ListaSeguro";
    }

    @GetMapping("/new")
    public String nuevoseguroFrm(Model model) {
        model.addAttribute("seguro", new Seguro());
        return "NuevoSeguro";
    }

    @PostMapping("/save")
    public String guardarNuevoseguro(@ModelAttribute("seguro") Seguro seguro) {
        seguroRepository.save(seguro);
        return "redirect:/seguro";
    }
    
}
