package com.tareitas.tareitas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

// @Entity y @Table le dicen a PostgreSQL: "fabrica una tabla llamada tasks usando este molde"
@Entity
@Table(name = "tasks")
public class Task {

    // @Id y @GeneratedValue le ponen automáticamente una etiqueta numérica única (1, 2, 3...) a cada pastel que entra al horno
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // @NotBlank es el inspector de calidad: no deja hornear ningún pastel que venga sin nombre
    @NotBlank(message = "El nombre no puede estar vacío")
    @Column(nullable = false)
    private String name;

    // Columna para la descripción con capacidad hasta de 500 caracteres
    @Column(length = 500)
    private String description;

    // @NotNull exige que siempre venga una fecha de entrega, y @FutureOrPresent vigila que sea hoy o en el futuro
    @NotNull(message = "La fecha de entrega es requerida")
    @FutureOrPresent(message = "La fecha límite no puede ser anterior a hoy")
    private LocalDate dueDate;

    // @NotBlank vigila que el pastel siempre tenga un estado asignado ("TO DO", "IN PROGRESS", "DONE")
    @NotBlank(message = "El estado es obligatorio")
    private String status;

    // Categoría del pastel ("Desarrollo", "Estudio", etc.)
    private String category;

    // Bandera que indica si ya está terminado (nace en false por defecto)
    @Column(nullable = false)
    private boolean completed = false;

    // Constructor vacío: crea la cajita o molde vacío para que Hibernate lo rellene paso a paso cuando saca datos de PostgreSQL
    public Task() {
    }

    // Constructor con parámetros: arma un pastel completo cuando le pasamos todos sus ingredientes de una vez
    public Task(String name, String description, LocalDate dueDate, String status, String category, boolean completed) {
        this.name = name;
        this.description = description;
        this.dueDate = dueDate;
        this.status = status;
        this.category = category;
        this.completed = completed;
    }

    // --- VENTANILLAS DE LECTURA (get/is) Y MODIFICACIÓN (set) ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
