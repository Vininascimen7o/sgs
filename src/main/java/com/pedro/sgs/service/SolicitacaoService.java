/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pedro.sgs.service;

import com.pedro.sgs.entity.Categoria;
import com.pedro.sgs.entity.Solicitacao;
import com.pedro.sgs.entity.Solicitante;
import com.pedro.sgs.enums.StatusSolicitacao;
import com.pedro.sgs.repository.CategoriaRepository;
import com.pedro.sgs.repository.SolicitacaoRepository;
import com.pedro.sgs.repository.SolicitanteRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author vininascimen7o
 */
@Service
public class SolicitacaoService {

    @Autowired
    private SolicitacaoRepository repository;

    @Autowired
    private SolicitanteRepository solicitanteRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    public Solicitacao Salvar(Solicitacao solicitacao) {
        solicitacao.setStatus(StatusSolicitacao.SOLICITADO);
        return repository.save(solicitacao);
    }

    public Solicitacao salvar(Solicitacao solicitacao) {

        Long solicitanteId = solicitacao.getSolicitante().getId();
        Long categoriaId = solicitacao.getCategoria().getId();

        Solicitante solicitante = solicitanteRepository.findById(solicitanteId)
                .orElseThrow(() -> new RuntimeException("Solicitante não encontrado."));

        Categoria categoria = categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada."));

        solicitacao.setSolicitante(solicitante);
        solicitacao.setCategoria(categoria);
        solicitacao.setStatus(StatusSolicitacao.SOLICITADO);

        return repository.save(solicitacao);
    }

    public List<Solicitacao> listar() {
        return repository.findAll();
    }

    public Solicitacao atualizarStatus(long id, StatusSolicitacao novoStatus) {

        Solicitacao solicitacao = repository.findById(id).orElseThrow(() -> new RuntimeException("Solicitação não encontrada"));
        StatusSolicitacao statusAtual = solicitacao.getStatus();

        if (statusAtual == StatusSolicitacao.REJEITADO || statusAtual == StatusSolicitacao.CANCELADO) {
            throw new RuntimeException("Status final não pode ser alterado.");
        }
        if (statusAtual == StatusSolicitacao.SOLICITADO && novoStatus == StatusSolicitacao.LIBERADO) {
            solicitacao.setStatus(novoStatus);
        } else if (statusAtual == StatusSolicitacao.LIBERADO && novoStatus == StatusSolicitacao.APROVADO) {
            solicitacao.setStatus(novoStatus);
        } else if ((statusAtual == StatusSolicitacao.SOLICITADO || statusAtual == StatusSolicitacao.LIBERADO) && novoStatus == StatusSolicitacao.REJEITADO) {
            solicitacao.setStatus(novoStatus);
        } else if (statusAtual == StatusSolicitacao.APROVADO && novoStatus == StatusSolicitacao.CANCELADO) {
            solicitacao.setStatus(novoStatus);
        } else {
            throw new RuntimeException("Transição de status inválida.");
        }

        return repository.save(solicitacao);
    }

    public List<Object[]> listarComJoin() {
        return repository.buscarComJoin();
    }

    public List<Object[]> listarComFiltros(StatusSolicitacao status, Long categoriaId, LocalDate dataInicio, LocalDate dataFim) {

        String statusTexto = status != null ? status.name() : null;

        return repository.listarComFiltros(statusTexto, categoriaId, dataInicio, dataFim);
    }

    public void deletar(Long id) {

        if (!repository.existsById(id)) {
            throw new RuntimeException("Solicitação não encontrada.");
        }

        repository.deleteById(id);
    }

}
