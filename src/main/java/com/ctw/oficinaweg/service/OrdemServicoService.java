package com.ctw.oficinaweg.service;

import com.ctw.oficinaweg.domain.model.OrdemServico;
import com.ctw.oficinaweg.domain.model.Usuario;
import com.ctw.oficinaweg.infra.repository.OrdemServicoRepository;
import com.ctw.oficinaweg.infra.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrdemServicoService {

    private final OrdemServicoRepository ordemServicoRepository;
    private final UsuarioRepository usuarioRepository;

    public void abrirOrdem(Long professorId, String equipamento, String defeito, List<Long> alunos){
        Usuario professor = usuarioRepository.findById(professorId)
                .orElseThrow(() -> new RuntimeException("Professor não encontrado!"));

        if (!"PROFESSOR".equals(professor.getTipo())) {
            throw new RuntimeException("Usuário não é professor!");
        }

        OrdemServico ordemServico = new OrdemServico();
        ordemServico.setEquipamento(equipamento);
        ordemServico.setDefeito(defeito);
        ordemServico.setProfessorResponsavel(professor);
        ordemServico.setAlunosEscalados(alunos);
        ordemServico.setStatus("EXECUTANDO");

        ordemServicoRepository.save(ordemServico);
        System.out.println("ORDEM DE SERVIÇO GERADA!");
    }

    public void registrarExecucao(Long ordemProducaoId, Long alunoId, String materiais, String laudo) {
      OrdemServico ordemServico = ordemServicoRepository.findById(ordemProducaoId)
              .orElseThrow(()-> new RuntimeException("Ordem de serviço não encontrada"));

      if(!ordemServico.getAlunosEscalados().contains(alunoId)){
          throw new RuntimeException("Acesso negado: Aluno não pode ser escalado para essa Ordem de Serviço");
      }

      if(!"EXECUTANDO".equals(ordemServico.getStatus())){
          throw new RuntimeException("Status inválido para registro");
      }

      ordemServico.setMateriais(materiais);
      ordemServico.setLaudo(laudo);
      ordemServico.setStatus("AGUARDANDO_APROVAÇÃO");

      ordemServicoRepository.save(ordemServico);
        System.out.println("Execução Registrada");
    }

    public void encerrarOrdem(Long ordemServicoId, Long professorId) {
        OrdemServico ordemServico = ordemServicoRepository.findById(ordemServicoId)
                .orElseThrow(()-> new RuntimeException("Ordem de Serviço não encontrada!"));

        if(!ordemServico.getProfessorResponsavel().getId().equals(professorId)){
            throw new RuntimeException("Aprovação negada: Você não é o responsável");
        }

        ordemServico.setStatus("CONCLUIDA");
        ordemServicoRepository.save(ordemServico);
        System.out.println("Ordem Finalizada");
    }
}
