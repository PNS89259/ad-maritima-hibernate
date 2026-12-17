package com.mycompany.hibernate.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Histórico de mantenimientos realizados (o previstos) sobre un Barco.
 * Lado dueño de la relación 1:N con Barco.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Mantenimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nota: NO usamos @PastOrPresent porque los mantenimientos previstos
    // (realizado = false) pueden tener fecha futura.
    @NotNull(message = "La fecha es obligatoria")
    @Column(nullable = false)
    private LocalDate fecha;

    @NotNull(message = "El tipo es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoMantenimiento tipo;

    @NotBlank(message = "La descripción no puede estar vacía")
    @Size(max = 500, message = "La descripción no puede superar los 500 caracteres")
    @Column(nullable = false, length = 500)
    private String descripcion;

    @NotNull(message = "El coste es obligatorio")
    @DecimalMin(value = "0.0", inclusive = true, message = "El coste no puede ser negativo")
    @Digits(integer = 8, fraction = 2, message = "El coste no debe superar 99999999,99")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal coste;

    @Size(max = 100)
    @Column(length = 100)
    private String taller;

    @Column(nullable = false)
    private boolean realizado = true;

    // LAZY explícito: la default de @ManyToOne es EAGER (mala práctica para rendimiento).
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "barco_id", nullable = false)
    @ToString.Exclude
    private Barco barco;

    /** Constructor de conveniencia (sin id ni relación, igual que el resto de entidades). */
    public Mantenimiento(LocalDate fecha, TipoMantenimiento tipo, String descripcion,
                         BigDecimal coste, String taller, boolean realizado) {
        this.fecha = fecha;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.coste = coste;
        this.taller = taller;
        this.realizado = realizado;
    }
}