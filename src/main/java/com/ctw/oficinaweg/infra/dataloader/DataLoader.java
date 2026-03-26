package com.ctw.oficinaweg.infra.dataloader;

import com.ctw.oficinaweg.domain.model.Usuario;
import com.ctw.oficinaweg.infra.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Order(1)
public class DataLoader implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;

    @Override
    public void run(String... args) throws Exception {

        usuarioRepository.save(new Usuario("Professor Ricardo (WEG)", "PROFESSOR"));
        usuarioRepository.save(new Usuario("Professor Alexandre (WEG)", "PROFESSOR"));

        for (int i = 1; i <= 10; i++) {
            usuarioRepository.save(new Usuario( "Estudante_" + i, "ALUNO"));
        }

        System.out.println("Banco H2 populado com sucesso");
    }
}
