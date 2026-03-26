package com.ctw.oficinaweg.infra.strategy;

import com.ctw.oficinaweg.domain.strategy.MenuStrategy;
import com.ctw.oficinaweg.service.OrdemServicoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
@RequiredArgsConstructor
public class RegistrarExecucaoStrategy implements MenuStrategy {

    private final OrdemServicoService ordemServicoService;

    @Override
    public int getOpcao() {
        return 3;
    }

    @Override
    public String getDescricao() {
        return "Registrar Execução(Aluno)";
    }

    @Override
    public void executar(Scanner scanner) {
        System.out.println("ID da Ordem de Produção");
        Long ordemProducaoId = scanner.nextLong();
        scanner.nextLine();
        System.out.println("Seu ID de aluno");
        Long alunoId = scanner.nextLong();
        scanner.nextLine();
        System.out.println("Materiais");
        String materiais = scanner.nextLine();
        System.out.println("Laudo técnico");
        String laudo = scanner.nextLine();

        try {
            ordemServicoService.registrarExecucao(ordemProducaoId,alunoId,materiais,laudo);
        }catch (Exception e){
            System.out.println("ERRO: " + e.getMessage());
        }
    }
}
