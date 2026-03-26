package com.ctw.oficinaweg.infra.strategy;

import com.ctw.oficinaweg.domain.strategy.MenuStrategy;
import com.ctw.oficinaweg.infra.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
@RequiredArgsConstructor
public class ListarUsuariosStrategy implements MenuStrategy {

    private final UsuarioRepository usuarioRepository;

    @Override
    public int getOpcao() {
        return 4;
    }

    @Override
    public String getDescricao() {
        return "Listar Todos os Usuários (Ver IDs)";
    }

    @Override
    public void executar(Scanner scanner) {
        System.out.println("\n========= LISTA DE USUÁRIOS NO SISTEMA =========");
        System.out.printf("%-5s | %-25s | %-10s%n", "ID", "NOME", "TIPO");
        System.out.println("------------------------------------------------");

        usuarioRepository.findAll().forEach(user -> {
            System.out.printf("%-5d | %-25s | %-10s%n",
                    user.getId(),
                    user.getNome(),
                    user.getTipo());
        });

        System.out.println("================================================");
        System.out.println("Pressione ENTER para voltar ao menu...");
        scanner.nextLine();

    }
}
