/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pedro.sgs.repository;

import com.pedro.sgs.entity.Solicitacao;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author vininascimen7o
 */
public interface SolicitacaoRepository extends JpaRepository<Solicitacao, Long> {

    public Solicitacao save(Solicitacao solicitacao);

    @Query(value = """
    SELECT s.id, s.descricao, s.valor, s.data_solicitacao, s.status,
           so.nome AS solicitante,
           c.nome AS categoria
    FROM solicitacao s
    JOIN solicitante so ON s.solicitante_id = so.id
    JOIN categoria c ON s.categoria_id = c.id """, nativeQuery = true)
    List<Object[]> buscarComJoin();

    @Query(value = """
    SELECT 
        s.id,
        so.nome AS nome_solicitante,
        so.cpf_cnpj,
        c.nome AS nome_categoria,
        s.status,
        s.valor,
        s.data_solicitacao,
        s.descricao
    FROM solicitacao s
    JOIN solicitante so ON s.solicitante_id = so.id
    JOIN categoria c ON s.categoria_id = c.id
    WHERE (:status IS NULL OR s.status = :status)
      AND (:categoriaId IS NULL OR c.id = :categoriaId)
      AND (CAST(:dataInicio AS DATE) IS NULL OR s.data_solicitacao >= CAST(:dataInicio AS DATE))
      AND (CAST(:dataFim AS DATE) IS NULL OR s.data_solicitacao <= CAST(:dataFim AS DATE))
""", nativeQuery = true)
    List<Object[]> listarComFiltros(
            @Param("status") String status,
            @Param("categoriaId") Long categoriaId,
            @Param("dataInicio") LocalDate dataInicio,
            @Param("dataFim") LocalDate dataFim
    );
}
