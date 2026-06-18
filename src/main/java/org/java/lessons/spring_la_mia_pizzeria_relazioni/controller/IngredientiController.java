package org.java.lessons.spring_la_mia_pizzeria_relazioni.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.java.lessons.spring_la_mia_pizzeria_relazioni.repository.IngredientiRepository;
import org.java.lessons.spring_la_mia_pizzeria_relazioni.repository.PizzaRepository;

import java.util.List;

import org.java.lessons.spring_la_mia_pizzeria_relazioni.model.Ingrediente;
import org.java.lessons.spring_la_mia_pizzeria_relazioni.model.Offerta;
import org.java.lessons.spring_la_mia_pizzeria_relazioni.model.Pizza;

import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

@Controller
@RequestMapping("/ingredienti")
public class IngredientiController {

    @Autowired
    private IngredientiRepository repository;

    @GetMapping
    private String index(Model model) {

        List<Ingrediente> ingredienti = repository.findAll();

        model.addAttribute("ingredienti", ingredienti);

        return "ingredienti/index";

    }

    @GetMapping("/create-new")
    private String ingredient(Model model) {

        Ingrediente ingredienti = new Ingrediente();

        model.addAttribute("ingredienti", ingredienti);

        return "ingredienti/create";

    }

    @PostMapping("/create-new")
    private String store(@Valid @ModelAttribute("ingredienti") Ingrediente ingredienti, BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            return "ingredienti/create";
        }

        repository.save(ingredienti);

        return "redirect:/ingredienti";

    }

    @PostMapping("/delete/{id}")
    private String delete(@PathVariable Integer id) {

        Ingrediente ingredientoToDelete = repository.findById(id).get();

        for (Pizza linkedPizza : ingredientoToDelete.getPizze()) {
            linkedPizza.getIngredienti().remove(ingredientoToDelete);
        }

        repository.delete(ingredientoToDelete);

        return "redirect:/ingredienti";

    }

}
