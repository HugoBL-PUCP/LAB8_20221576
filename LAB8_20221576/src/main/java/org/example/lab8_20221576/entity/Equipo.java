package org.example.lab8_20221576.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "equipo")
@Getter
@Setter

public class Equipo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "EquipoID", nullable = false)
    private Integer id;

    @Column(name = "EquipoNombre", nullable = false, unique = true)
    private String equipoNombre;

    @Column(name = "EquipoTag", nullable = false, unique = true, length = 5)
    private String equipoTag;

    @Column(name = "CapitanNombre", nullable = false)
    private String capitanNombre;

    @Column(name = "JugadoresCantidad", nullable = false)
    private Integer jugadoresCantidad;

    @Column(name = "Juego", nullable = false)
    private String juego;

    @Column(name = "Pais", nullable = false)
    private String pais;

    @Column(name = "Correo", nullable = false)
    private String correo;

    @Column(name = "Telefono", nullable = false, length = 9)
    private String telefono;
}
