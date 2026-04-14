package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class Productor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String cuit;

    @OneToOne(mappedBy = "productor", cascade = CascadeType.ALL)
    private PerfilProductor perfil;

    @OneToMany(mappedBy = "productor")
    private List<Campo> campos = new ArrayList<>();
}