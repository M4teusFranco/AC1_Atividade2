package com.example.ac1.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
public class Filme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    private Integer duracao;

    @ManyToOne
    @JoinColumn(name = "diretor_id")
    private Diretor diretor;

    public Filme(Long id, String titulo, Integer duracao, Diretor diretor) {
        this.id = id;
        this.titulo = titulo;
        this.duracao = duracao;
        this.diretor = diretor;
    }
}