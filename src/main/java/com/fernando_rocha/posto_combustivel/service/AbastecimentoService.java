package com.fernando_rocha.posto_combustivel.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.fernando_rocha.posto_combustivel.infrastructure.entities.Abastecimento;
import com.fernando_rocha.posto_combustivel.infrastructure.entities.BombasDeCombustivel;
import com.fernando_rocha.posto_combustivel.infrastructure.repositories.AbastecimentoRepostory;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AbastecimentoService {

    private final AbastecimentoRepostory abastecimentoRepostory;
    private final BombaDeCombustivelService bombaDeCombustivelService;

    public void abastecer(Integer idBomba, Long litros) {
        BombasDeCombustivel bomba = bombaDeCombustivelService.buscarBombaCombustivelPorId(idBomba);
        BigDecimal valorTotal = bomba.getTiposDeCombustivel()
                .getPrecoPorLitro().multiply(BigDecimal.valueOf(litros));

        Abastecimento abastecimento = Abastecimento.builder()
                .dataAbastecimento(LocalDate.now())
                .bombasDeCombustivel(bomba)
                .valorTotal(valorTotal)
                .quantidadeLitros(litros)
                .build();

        abastecimentoRepostory.save(abastecimento);
    }

    public List<Abastecimento> buscarAbastecimentos() {
        return abastecimentoRepostory.findAll();
    }

}
