package com.mycompany.hibernate.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.Date;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Regata {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede superar los 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nombre;

    @NotBlank(message = "El lugar es obligatorio")
    @Size(max = 100, message = "El lugar no puede superar los 100 caracteres")
    @Column(nullable = false, length = 100)
    private String lugar;

    @NotNull(message = "La fecha es obligatoria")
    @Temporal(TemporalType.DATE)
    @Column(nullable = false)
    private Date fecha;

    @Min(value = 1, message = "La distancia debe ser al menos 1 milla náutica")
    @Max(value = 10000, message = "La distancia no puede superar las 10000 millas náuticas")
    @Column(nullable = false)
    private int distancia;

    @ManyToMany(mappedBy = "regatas")
    @ToString.Exclude
    private List<Barco> barcos = new ArrayList<>();

    public Regata(String nombre, String lugar, Date fecha, int distancia) {
        this.nombre = nombre;
        this.lugar = lugar;
        this.fecha = fecha;
        this.distancia = distancia;
    }
}