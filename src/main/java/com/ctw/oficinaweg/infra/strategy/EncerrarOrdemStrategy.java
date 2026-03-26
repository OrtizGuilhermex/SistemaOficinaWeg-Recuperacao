package com.ctw.oficinaweg.infra.strategy;

import com.ctw.oficinaweg.domain.strategy.MenuStrategy;
import com.ctw.oficinaweg.service.OrdemServicoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
@RequiredArgsConstructor
public class EncerrarOrdemStrategy implements MenuStrategy {

    private final OrdemServicoService ordemServicoService;

    @Override
    public int getOpcao() {
        return 2;
    }

    @Override
    public String getDescricao() {
        return "Aprovar e Encerrar Ordem de Produção(PROFESSOR)";
    }

    @Override
    public void executar(Scanner scanner) {
        System.out.println("ID da Ordem de produção: ");
        Long ordemProducaoId = scanner.nextLong();
        System.out.println("Id do professor");
        Long professorId = scanner.nextLong();
        scanner.nextLine();

        try {
            ordemServicoService.encerrarOrdem(ordemProducaoId,professorId);
        }catch (Exception e){
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
