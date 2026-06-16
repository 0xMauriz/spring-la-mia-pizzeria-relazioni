package org.java.lessons.spring_la_mia_pizzeria_relazioni.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
@Table(name = "offerta")
public class Offerta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @FutureOrPresent(message = "La data di inizio dell'offerta deve essere nel presente o nel futuro")
    @Column(name = "offer_start_time")
    private LocalDate offerStartTime;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @Future(message = "La data di fine dell'offerta deve essere nel futuro")
    @Column(name = "offer_end_time")
    private LocalDate offerEndTime;

    @NotBlank(message = "title can not be null, empty or blank ")
    @Column(name = "title")
    private String title;

    @ManyToOne
    @JoinColumn(name = "pizza_id", nullable = false)
    private Pizza pizza;

    public Integer getId() {
        return this.id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getOfferStartTime() {
        return this.offerStartTime;
    }

    public void setOfferStartTime(LocalDate offerStartTime) {
        this.offerStartTime = offerStartTime;
    }

    public LocalDate getOfferEndTime() {
        return this.offerEndTime;
    }

    public void setOfferEndTime(LocalDate offerEndTime) {
        this.offerEndTime = offerEndTime;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Pizza getPizza() {
        return this.pizza;
    }

    public void setPizza(Pizza pizza) {
        this.pizza = pizza;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s €", this.title, this.offerStartTime, this.offerEndTime);
    }

}
