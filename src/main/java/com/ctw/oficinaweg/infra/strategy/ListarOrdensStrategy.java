package com.ctw.oficinaweg.infra.strategy;

import com.ctw.oficinaweg.domain.model.OrdemServico;
import com.ctw.oficinaweg.domain.strategy.MenuStrategy;
import com.ctw.oficinaweg.infra.repository.OrdemServicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
@RequiredArgsConstructor
public class ListarOrdensStrategy implements MenuStrategy {

    private final OrdemServicoRepository ordemServicoRepository;

    @Override
    public int getOpcao() {
        return 5;
    }

    @Override
    public String getDescricao() {
        return "Listar Todas Ordens de Serviço";
    }

    @Override
    public void executar(Scanner scanner) {
        System.out.println("\n========= ORDENS DE SERVIÇO NO H2 =========");
        List<OrdemServico> ordens = ordemServicoRepository.findAll();

        if(ordens.isEmpty()){
            System.out.println("Nenhuma Ordem cadastrada");
        }else {
            System.out.printf("%-3s | %-15s | %-20s | %-20s | %-5s%n " , "ID", "EQUIPAMENTO", "STATUS", "PROFESSOR", "ID_PR");
            System.out.println("------------------------------------------------------------");
            ordens.forEach(ordemServico -> {
                System.out.printf("%-3d | %-15s | %-20s | %-20s | %-5d%n",
                        ordemServico.getId(),
                        ordemServico.getEquipamento(),
                        ordemServico.getStatus(),
                        ordemServico.getProfessorResponsavel().getNome(),
                        ordemServico.getProfessorResponsavel().getId());
            });
        }

        System.out.println("============================================================");
        System.out.println("Pressione ENTER para voltar...");
        scanner.nextLine();

    }
}
