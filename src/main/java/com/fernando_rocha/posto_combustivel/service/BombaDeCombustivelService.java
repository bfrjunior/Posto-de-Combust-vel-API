package com.fernando_rocha.posto_combustivel.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.fernando_rocha.posto_combustivel.infrastructure.entities.BombasDeCombustivel;
import com.fernando_rocha.posto_combustivel.infrastructure.repositories.BombaDeCombustiveRepostory;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BombaDeCombustivelService {

    private final BombaDeCombustiveRepostory bombaDeCombustiveRepostory;

    public void criar(BombasDeCombustivel bombasDeCombustivel) {
        bombaDeCombustiveRepostory.save(bombasDeCombustivel);
    }

    public List<BombasDeCombustivel> buscarBombasDeCombustivel() {
        return bombaDeCombustiveRepostory.findAll();
    }

    public BombasDeCombustivel buscarBombaCombustivelPorId(Integer id) {
        return bombaDeCombustiveRepostory.findById(id)
                .orElseThrow(() -> new NullPointerException("Bomba de combustível não encontrada pelo id" + id));
    }

    @Transactional
    public void deletarBombaCombustivel(Integer id) {
        bombaDeCombustiveRepostory.deleteById(id);
    }

    public void alterarBombaCombustivel(Integer id, BombasDeCombustivel bombasDeCombustivel) {
        BombasDeCombustivel bomba = buscarBombaCombustivelPorId(id);
        bombasDeCombustivel.setId(bomba.getId());
        bombaDeCombustiveRepostory.save(bombasDeCombustivel);
    }

}
