package com.tareitas.tareitas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;


@Entity
@Table(name = "tasks")
public class Task {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotBlank(message = "El nombre no puede estar vacío")
    @Column(nullable = false)
    private String name;


    @Column(length = 500)
    private String description;


    @NotNull(message = "La fecha de entrega es requerida")
    @FutureOrPresent(message = "La fecha límite no puede ser anterior a hoy")
    private LocalDate dueDate;


    @NotBlank(message = "El estado es obligatorio")
    private String status;

    // Categoría del pastel ("Desarrollo", "Estudio", etc.)
    private String category;


    @Column(nullable = false)
    private boolean completed = false;


    public Task() {
    }

 Task(String name, String description, LocalDate dueDate, String status, String category, boolean completed) {
        this.name = name;
        this.description = description;
        this.dueDate = dueDate;
        this.status = status;
        this.category = category;
        this.completed = completed;
    }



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
