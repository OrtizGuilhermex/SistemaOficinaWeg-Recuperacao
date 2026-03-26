package com.ctw.oficinaweg.infra.strategy;

import com.ctw.oficinaweg.domain.strategy.MenuStrategy;
import com.ctw.oficinaweg.infra.repository.OrdemServicoRepository;
import com.ctw.oficinaweg.infra.repository.UsuarioRepository;
import com.ctw.oficinaweg.service.OrdemServicoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
@RequiredArgsConstructor
public class AbrirOrdemProducaoStrategy implements MenuStrategy {

    private final OrdemServicoService ordemServicoService;

    @Override
    public int getOpcao() {
        return 1;
    }

    @Override
    public String getDescricao() {
        return "Abrir Ordem de Serviço (Professor)";
    }

    @Override
    public void executar(Scanner scanner) {
        System.out.println("Seu ID de professor");
        Long professorId = scanner.nextLong();
        scanner.nextLine();
        System.out.println("Equipamento");
        String equipamento = scanner.nextLine();
        System.out.println("Defeito");
        String defeito = scanner.nextLine();

        System.out.println("ID aluno 1: ");
        Long aluno1 = scanner.nextLong();

        System.out.println("ID aluno 2: ");
        Long aluno2 = scanner.nextLong();
        scanner.nextLine();

        try{
            ordemServicoService.abrirOrdem(professorId,equipamento,defeito, List.of(aluno1,aluno2));
        }catch (Exception e){
            System.out.println("Erro: " + e.getMessage());
        }


    }
}
