package com.mycompany.hibernate.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Barco {

    // ─────────── ATRIBUTOS ───────────
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede superar los 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nombre;

    @NotBlank(message = "El tipo es obligatorio")
    @Size(max = 50, message = "El tipo no puede superar los 50 caracteres")
    @Column(nullable = false, length = 50)
    private String tipo;

    @Min(value = 1, message = "La eslora debe ser al menos 1 metro")
    @Max(value = 200, message = "La eslora no puede superar los 200 metros")
    @Column(nullable = false)
    private int eslora;

    @Min(value = 1, message = "La manga debe ser al menos 1 metro")
    @Max(value = 50, message = "La manga no puede superar los 50 metros")
    @Column(nullable = false)
    private int manga;

    @Min(value = 1, message = "La capacidad debe ser al menos 1 persona")
    @Max(value = 500, message = "La capacidad no puede superar las 500 personas")
    @Column(nullable = false)
    private int capacidad;

    // ─────────── RELACIONES (apartados 5.3, 5.4 y 5.5 del libro) ───────────
    // (aquí iremos añadiendo las relaciones)
    @OneToOne(mappedBy = "barco", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    private Amarre amarre;

    @ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    @JoinTable(
            name = "barco_regata",
            joinColumns = @JoinColumn(name = "barco_id"),
            inverseJoinColumns = @JoinColumn(name = "regata_id"))
    @ToString.Exclude
    private List<Regata> regatas = new ArrayList<>();

    // Relación 1:N — un barco tiene un histórico de mantenimientos.
    // cascade=ALL + orphanRemoval=true: al borrar el barco se borran sus mantenimientos;
    // al quitar uno de la lista, JPA lo elimina automáticamente.
    @OneToMany(mappedBy = "barco", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    private List<Mantenimiento> mantenimientos = new ArrayList<>();

    // ─────────── CONSTRUCTOR DE CONVENIENCIA ───────────
    public Barco(String nombre, String tipo, int eslora, int manga, int capacidad) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.eslora = eslora;
        this.manga = manga;
        this.capacidad = capacidad;
    }

    // ─────────── HELPERS BIDIRECCIONALES ───────────
    /** Helper bidireccional: añade un mantenimiento y mantiene la consistencia del lado dueño. */
    public void addMantenimiento(Mantenimiento mantenimiento) {
        mantenimientos.add(mantenimiento);
        mantenimiento.setBarco(this);
    }

    /**
     * Helper bidireccional: elimina un mantenimiento de la colección.
     *
     * NOTA: NO hacemos mantenimiento.setBarco(null) porque barco_id es NOT NULL.
     * orphanRemoval=true se encarga de borrar la fila huérfana al hacer flush.
     */
    public void removeMantenimiento(Mantenimiento mantenimiento) {
        mantenimientos.remove(mantenimiento);
    }
}