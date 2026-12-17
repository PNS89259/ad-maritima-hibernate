package com.mycompany.hibernate.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Amarre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "La ubicación es obligatoria")
    @Size(max = 20, message = "La ubicación no puede superar los 20 caracteres")
    @Column(nullable = false, length = 20)
    private String ubicacion;

    @DecimalMin(value = "0.0", inclusive = true, message = "El precio no puede ser negativo")
    @Column(nullable = false)
    private double precio;

    @Min(value = 1, message = "La profundidad debe ser al menos 1 metro")
    @Max(value = 50, message = "La profundidad no puede superar los 50 metros")
    @Column(nullable = false)
    private int profundidad;

    @Min(value = 1, message = "La longitud debe ser al menos 1 metro")
    @Max(value = 100, message = "La longitud no puede superar los 100 metros")
    @Column(nullable = false)
    private int longitud;

    @Column(nullable = false)
    private boolean electricidad;

    // (aquí irá la relación 1:1 con Barco)
    @OneToOne
    @JoinColumn(name = "barco_id", unique = true)
    @ToString.Exclude
    private Barco barco;

    public Amarre(String ubicacion, double precio, int profundidad,
                  int longitud, boolean electricidad) {
        this.ubicacion = ubicacion;
        this.precio = precio;
        this.profundidad = profundidad;
        this.longitud = longitud;
        this.electricidad = electricidad;
    }
}