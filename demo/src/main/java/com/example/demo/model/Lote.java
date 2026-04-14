package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class Lote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer numero;

    @Column(nullable = false)
    private Double superficie;

    @ManyToOne
    @JoinColumn(name = "campo_id", nullable = false)
    private Campo campo;

    @OneToOne(mappedBy = "lote", cascade = CascadeType.ALL)
    private Suelo suelo;

    @OneToMany(mappedBy = "lote")
    private List<Siembra> siembras = new ArrayList<>();
}
