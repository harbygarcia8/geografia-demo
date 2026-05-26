package com.asys.demo.persistencia.entidades;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pais")
@Getter
@Setter
@NoArgsConstructor
public class PaisEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre")
    private String name;

    @Column(name = "codigo")
    private String code;

    @Column(name = "poblacion")
    private int population;

    @OneToMany(
            mappedBy = "pais",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    private List<DepartamentoEntity> departamento = new ArrayList<>();


}
