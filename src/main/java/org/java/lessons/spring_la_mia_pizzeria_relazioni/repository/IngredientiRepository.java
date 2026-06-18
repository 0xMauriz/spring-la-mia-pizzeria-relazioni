package org.java.lessons.spring_la_mia_pizzeria_relazioni.repository;

import org.java.lessons.spring_la_mia_pizzeria_relazioni.model.Ingrediente;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IngredientiRepository extends JpaRepository<Ingrediente, Integer> {

}
