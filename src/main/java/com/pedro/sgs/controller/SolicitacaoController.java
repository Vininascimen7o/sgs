/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pedro.sgs.controller;

import com.pedro.sgs.entity.Categoria;
import com.pedro.sgs.entity.Solicitacao;
import com.pedro.sgs.enums.StatusSolicitacao;
import com.pedro.sgs.service.SolicitacaoService;
import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author vininascimen7o
 */
@RestController
@RequestMapping("/solicitacoes")
public class SolicitacaoController {

    @Autowired
    private SolicitacaoService service;

    @PostMapping
    public Solicitacao salvar(@RequestBody Solicitacao solicitacao) {
        return service.salvar(solicitacao);
    }

    @GetMapping
    public List<Solicitacao> listar() {
        return service.listar();
    }

    @PutMapping("/{id}/status")
    public Solicitacao atualizarStatus(
            @PathVariable Long id,
            @RequestParam StatusSolicitacao status) {

        return service.atualizarStatus(id, status);
    }

    @GetMapping("/relatorio")
    public List<Object[]> relatorio() {
        return service.listarComJoin();
    }

    @GetMapping("/filtros")
    public List<Object[]> listarComFiltros(
            @RequestParam(required = false) StatusSolicitacao status,
            @RequestParam(required = false) Long categoriaId,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataInicio,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataFim) {

        return service.listarComFiltros(status, categoriaId, dataInicio, dataFim);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
