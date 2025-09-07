package com.fernando_rocha.posto_combustivel.infrastructure.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fernando_rocha.posto_combustivel.infrastructure.entities.Abastecimento;

public interface AbastecimentoRepostory extends JpaRepository<Abastecimento, Integer> {

}
