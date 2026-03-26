package com.ctw.oficinaweg.domain.strategy;

import java.util.Scanner;

public interface MenuStrategy {
    int getOpcao();
    String getDescricao();
    void executar(Scanner scanner);

}
