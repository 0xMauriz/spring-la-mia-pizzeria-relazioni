package org.java.lessons.spring_la_mia_pizzeria_relazioni.controller;

import org.java.lessons.spring_la_mia_pizzeria_relazioni.model.Offerta;
import org.java.lessons.spring_la_mia_pizzeria_relazioni.model.Pizza;
import org.java.lessons.spring_la_mia_pizzeria_relazioni.repository.OfferteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/offerta")
public class OfferteController {

    @Autowired
    private OfferteRepository repository;

    @PostMapping("/create")
    private String store(@Valid @ModelAttribute("offerta") Offerta offerta, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            return "offerte/create";
        }

        repository.save(offerta);

        return "redirect:/pizze";

    }

    @GetMapping("/edit-offer/{id}")
    private String edit(@PathVariable("id") Integer id, Model model) {

        model.addAttribute("offerta", repository.findById(id).get());

        return "offerte/editPage";

    }

    @PostMapping("/edit-offer/{id}")
    private String update(@Valid @ModelAttribute("offerta") Offerta editedOfferta, BindingResult bindingResult,
            Model model) {
        if (bindingResult.hasErrors()) {
            return "offerta/editPage";
        }

        repository.save(editedOfferta);

        return "redirect:/pizze";
    }

}
