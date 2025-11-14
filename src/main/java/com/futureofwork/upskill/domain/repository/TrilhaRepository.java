package com.futureofwork.upskill.domain.repository;

import com.futureofwork.upskill.domain.model.Trilha;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrilhaRepository extends JpaRepository<Trilha, Long> {

    boolean existsByNomeIgnoreCase(String nome);
}
