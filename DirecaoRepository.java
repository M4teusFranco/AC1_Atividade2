package com.example.ac1.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.ac1.models.Diretor;

@Repository
public interface DirecaoRepository extends JpaRepository<Diretor, Long> {
    List<Diretor> findByNomeLike(String nome);

    @Query("SELECT d FROM Diretor d LEFT JOIN FETCH d.filmes WHERE d.id = :id")
Diretor buscarDiretorComFilmes(@Param("id") Long id);
}