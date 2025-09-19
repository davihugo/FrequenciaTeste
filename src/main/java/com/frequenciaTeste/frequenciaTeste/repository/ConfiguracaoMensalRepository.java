package com.frequenciaTeste.frequenciaTeste.repository;

import com.frequenciaTeste.frequenciaTeste.entity.ConfiguracaoMensal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ConfiguracaoMensalRepository extends JpaRepository<ConfiguracaoMensal, Long> {
    
    // Buscar configuração específica
    Optional<ConfiguracaoMensal> findByAnoAndMes(Integer ano, Integer mes);
    
    // Buscar configurações de um ano
    List<ConfiguracaoMensal> findByAnoOrderByMes(Integer ano);
    
    // Buscar por status
    List<ConfiguracaoMensal> findByStatusMes(String statusMes);
    
    // Buscar meses abertos
    @Query("SELECT cm FROM ConfiguracaoMensal cm WHERE cm.statusMes = 'ABERTO'")
    List<ConfiguracaoMensal> findMesesAbertos();
    
    // Buscar meses fechados
    @Query("SELECT cm FROM ConfiguracaoMensal cm WHERE cm.statusMes = 'FECHADO'")
    List<ConfiguracaoMensal> findMesesFechados();
    
    // Verificar se pode alterar frequência
    @Query("SELECT cm FROM ConfiguracaoMensal cm " +
           "WHERE cm.ano = :ano AND cm.mes = :mes " +
           "AND cm.statusMes = 'ABERTO' " +
           "AND (cm.dataLimiteLancamento IS NULL OR cm.dataLimiteLancamento >= :dataAtual)")
    Optional<ConfiguracaoMensal> findMesPermiteAlteracao(
        @Param("ano") Integer ano, 
        @Param("mes") Integer mes, 
        @Param("dataAtual") LocalDate dataAtual
    );
    
    // Buscar meses com prazo vencido
    @Query("SELECT cm FROM ConfiguracaoMensal cm " +
           "WHERE cm.statusMes = 'ABERTO' " +
           "AND cm.dataLimiteLancamento < :dataAtual")
    List<ConfiguracaoMensal> findMesesComPrazoVencido(@Param("dataAtual") LocalDate dataAtual);
    
    // Buscar próximos fechamentos
    @Query("SELECT cm FROM ConfiguracaoMensal cm " +
           "WHERE cm.statusMes = 'ABERTO' " +
           "AND cm.dataFechamentoFolha BETWEEN :dataInicio AND :dataFim " +
           "ORDER BY cm.dataFechamentoFolha ASC")
    List<ConfiguracaoMensal> findProximosFechamentos(
        @Param("dataInicio") LocalDate dataInicio,
        @Param("dataFim") LocalDate dataFim
    );
    
    // Verificar se existe configuração
    boolean existsByAnoAndMes(Integer ano, Integer mes);
}
