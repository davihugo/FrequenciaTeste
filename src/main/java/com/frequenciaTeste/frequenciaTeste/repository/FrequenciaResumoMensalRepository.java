package com.frequenciaTeste.frequenciaTeste.repository;

import com.frequenciaTeste.frequenciaTeste.entity.FrequenciaResumoMensal;
import com.frequenciaTeste.frequenciaTeste.entity.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface FrequenciaResumoMensalRepository extends JpaRepository<FrequenciaResumoMensal, Long> {
    
    // Buscar resumo específico
    Optional<FrequenciaResumoMensal> findByFuncionarioAndAnoAndMes(Funcionario funcionario, Integer ano, Integer mes);
    
    // Buscar por funcionário
    List<FrequenciaResumoMensal> findByFuncionarioIdAndAnoAndMes(Long funcionarioId, Integer ano, Integer mes);
    
    // Buscar todos de um mês
    List<FrequenciaResumoMensal> findByAnoAndMes(Integer ano, Integer mes);
    
    // Buscar por funcionário e ano
    List<FrequenciaResumoMensal> findByFuncionarioIdAndAnoOrderByMes(Long funcionarioId, Integer ano);
    
    // Buscar por status de fechamento
    List<FrequenciaResumoMensal> findByAnoAndMesAndStatusFechamento(Integer ano, Integer mes, String statusFechamento);
    
    // Ranking por presença
    @Query("SELECT frm FROM FrequenciaResumoMensal frm " +
           "WHERE frm.ano = :ano AND frm.mes = :mes " +
           "ORDER BY frm.percentualPresenca DESC")
    List<FrequenciaResumoMensal> findRankingPresencaPorMes(@Param("ano") Integer ano, @Param("mes") Integer mes);
    
    // Funcionários com baixa presença
    @Query("SELECT frm FROM FrequenciaResumoMensal frm " +
           "WHERE frm.ano = :ano AND frm.mes = :mes " +
           "AND frm.percentualPresenca < :percentualMinimo " +
           "ORDER BY frm.percentualPresenca ASC")
    List<FrequenciaResumoMensal> findFuncionariosBaixaPresenca(
        @Param("ano") Integer ano, 
        @Param("mes") Integer mes, 
        @Param("percentualMinimo") BigDecimal percentualMinimo
    );
    
    // Estatísticas por departamento
    @Query("SELECT f.departamento, " +
           "AVG(frm.percentualPresenca) as mediaPresenca, " +
           "AVG(frm.totalHorasTrabalhadas) as mediaHoras, " +
           "COUNT(frm) as totalFuncionarios " +
           "FROM FrequenciaResumoMensal frm " +
           "JOIN frm.funcionario f " +
           "WHERE frm.ano = :ano AND frm.mes = :mes " +
           "GROUP BY f.departamento " +
           "ORDER BY mediaPresenca DESC")
    List<Object[]> findEstatisticasPorDepartamento(@Param("ano") Integer ano, @Param("mes") Integer mes);
    
    // Top performers do mês
    @Query("SELECT frm FROM FrequenciaResumoMensal frm " +
           "WHERE frm.ano = :ano AND frm.mes = :mes " +
           "AND frm.percentualPresenca >= 95.0 " +
           "AND frm.totalHorasExtras > 0 " +
           "ORDER BY frm.percentualPresenca DESC, frm.totalHorasExtras DESC")
    List<FrequenciaResumoMensal> findTopPerformers(@Param("ano") Integer ano, @Param("mes") Integer mes);
    
    // Funcionários que precisam de atenção
    @Query("SELECT frm FROM FrequenciaResumoMensal frm " +
           "WHERE frm.ano = :ano AND frm.mes = :mes " +
           "AND (frm.percentualPresenca < 85.0 OR frm.totalFaltas > 5) " +
           "ORDER BY frm.percentualPresenca ASC")
    List<FrequenciaResumoMensal> findFuncionariosAtencao(@Param("ano") Integer ano, @Param("mes") Integer mes);
    
    // Comparação mensal
    @Query("SELECT frm FROM FrequenciaResumoMensal frm " +
           "WHERE frm.funcionario.id = :funcionarioId " +
           "AND ((frm.ano = :ano AND frm.mes >= :mesInicio) OR " +
           "     (frm.ano = :ano + 1 AND frm.mes <= :mesFim)) " +
           "ORDER BY frm.ano, frm.mes")
    List<FrequenciaResumoMensal> findComparacaoMensal(
        @Param("funcionarioId") Long funcionarioId,
        @Param("ano") Integer ano,
        @Param("mesInicio") Integer mesInicio,
        @Param("mesFim") Integer mesFim
    );
    
    // Verificar se existe resumo
    boolean existsByFuncionarioIdAndAnoAndMes(Long funcionarioId, Integer ano, Integer mes);
    
    // Buscar resumos não fechados
    @Query("SELECT frm FROM FrequenciaResumoMensal frm " +
           "WHERE frm.statusFechamento != 'FECHADO' " +
           "ORDER BY frm.ano DESC, frm.mes DESC")
    List<FrequenciaResumoMensal> findResumosPendentes();
    
    // Média de presença por período
    @Query("SELECT AVG(frm.percentualPresenca) FROM FrequenciaResumoMensal frm " +
           "WHERE frm.ano = :ano AND frm.mes BETWEEN :mesInicio AND :mesFim")
    BigDecimal findMediaPresencaPorPeriodo(
        @Param("ano") Integer ano,
        @Param("mesInicio") Integer mesInicio,
        @Param("mesFim") Integer mesFim
    );
    
    // Total de horas trabalhadas no mês
    @Query("SELECT SUM(frm.totalHorasTrabalhadas) FROM FrequenciaResumoMensal frm " +
           "WHERE frm.ano = :ano AND frm.mes = :mes")
    BigDecimal findTotalHorasTrabalhadasMes(@Param("ano") Integer ano, @Param("mes") Integer mes);
    
    // Funcionários por faixa de presença
    @Query("SELECT " +
           "CASE " +
           "  WHEN frm.percentualPresenca >= 95 THEN 'EXCELENTE' " +
           "  WHEN frm.percentualPresenca >= 90 THEN 'BOM' " +
           "  WHEN frm.percentualPresenca >= 80 THEN 'REGULAR' " +
           "  ELSE 'CRITICO' " +
           "END as faixa, " +
           "COUNT(frm) as quantidade " +
           "FROM FrequenciaResumoMensal frm " +
           "WHERE frm.ano = :ano AND frm.mes = :mes " +
           "GROUP BY " +
           "CASE " +
           "  WHEN frm.percentualPresenca >= 95 THEN 'EXCELENTE' " +
           "  WHEN frm.percentualPresenca >= 90 THEN 'BOM' " +
           "  WHEN frm.percentualPresenca >= 80 THEN 'REGULAR' " +
           "  ELSE 'CRITICO' " +
           "END")
    List<Object[]> findDistribuicaoPresenca(@Param("ano") Integer ano, @Param("mes") Integer mes);
}
