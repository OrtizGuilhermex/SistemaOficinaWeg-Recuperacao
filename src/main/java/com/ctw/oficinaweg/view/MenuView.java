package com.ctw.oficinaweg.view;

import com.ctw.oficinaweg.domain.strategy.MenuStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
@Order(2)
public class MenuView implements CommandLineRunner {

    private final Map<Integer, MenuStrategy> comandos = new HashMap<>();
    private final Scanner scanner = new Scanner(System.in);

    public MenuView(List<MenuStrategy> strategies){
        strategies.forEach(strategy -> comandos.put(
                strategy.getOpcao(), strategy));
    }

    @Override
    public void run(String... args) {
        int opcao = -1;
        while (opcao != 0) {
            exibirMenu();
            try{
                String input = scanner.nextLine();
                opcao = Integer.parseInt(input);

                if(opcao == 0) {
                    System.out.println("Encerrando Sistema...");
                    break;
                }

                Optional.ofNullable(comandos.get(opcao))
                        .ifPresentOrElse(
                                cmd -> cmd.executar(scanner),
                                () -> System.out.println("Opção inválida")
                        );

            }catch (NumberFormatException e){
                System.out.println("ERRO: Digite apenas números inteiros");
                opcao = -1;
            }catch (Exception e){
                System.out.println("ERRO: " + e.getMessage());
            }
        }
    }

    private void exibirMenu(){
        System.out.println("===========================");
        System.out.println("    SISTEMA WEG OFICINA    ");
        System.out.println("===========================");
        comandos.values().stream()
                .sorted(Comparator.comparingInt(MenuStrategy::getOpcao))
                .forEach(comando -> System.out.println(comando.getOpcao()+ " - " + comando.getDescricao()));
        System.out.println("0 - Sair");
        System.out.println("Escolha: ");
    }
}
