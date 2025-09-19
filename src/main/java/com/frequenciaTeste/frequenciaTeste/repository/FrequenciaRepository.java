package com.frequenciaTeste.frequenciaTeste.repository;

import com.frequenciaTeste.frequenciaTeste.entity.Frequencia;
import com.frequenciaTeste.frequenciaTeste.entity.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface FrequenciaRepository extends JpaRepository<Frequencia, Long> {
    
    // Buscar frequência por funcionário e data
    Optional<Frequencia> findByFuncionarioAndData(Funcionario funcionario, LocalDate data);
    
    // Buscar frequências de um funcionário em um período
    @Query("SELECT f FROM Frequencia f WHERE f.funcionario.id = :funcionarioId " +
           "AND f.data BETWEEN :dataInicio AND :dataFim ORDER BY f.data")
    List<Frequencia> findByFuncionarioAndPeriodo(@Param("funcionarioId") Long funcionarioId,
                                                 @Param("dataInicio") LocalDate dataInicio,
                                                 @Param("dataFim") LocalDate dataFim);
    
    // Buscar frequências por mês e ano
    @Query("SELECT f FROM Frequencia f WHERE f.funcionario.id = :funcionarioId " +
           "AND EXTRACT(MONTH FROM f.data) = :mes " +
           "AND EXTRACT(YEAR FROM f.data) = :ano ORDER BY f.data")
    List<Frequencia> findByFuncionarioMesAno(@Param("funcionarioId") Long funcionarioId,
                                            @Param("mes") int mes,
                                            @Param("ano") int ano);
    
    // Contar presenças por funcionário em um período
    @Query("SELECT COUNT(f) FROM Frequencia f WHERE f.funcionario.id = :funcionarioId " +
           "AND f.data BETWEEN :dataInicio AND :dataFim AND f.status = 'P'")
    Long countPresencasByFuncionarioAndPeriodo(@Param("funcionarioId") Long funcionarioId,
                                              @Param("dataInicio") LocalDate dataInicio,
                                              @Param("dataFim") LocalDate dataFim);
    
    // Contar faltas por funcionário em um período
    @Query("SELECT COUNT(f) FROM Frequencia f WHERE f.funcionario.id = :funcionarioId " +
           "AND f.data BETWEEN :dataInicio AND :dataFim AND f.status = 'F'")
    Long countFaltasByFuncionarioAndPeriodo(@Param("funcionarioId") Long funcionarioId,
                                           @Param("dataInicio") LocalDate dataInicio,
                                           @Param("dataFim") LocalDate dataFim);
    
    // Buscar frequências por status em um período
    @Query("SELECT f FROM Frequencia f WHERE f.funcionario.id = :funcionarioId " +
           "AND f.data BETWEEN :dataInicio AND :dataFim AND f.status = :status ORDER BY f.data")
    List<Frequencia> findByFuncionarioStatusAndPeriodo(@Param("funcionarioId") Long funcionarioId,
                                                       @Param("status") String status,
                                                       @Param("dataInicio") LocalDate dataInicio,
                                                       @Param("dataFim") LocalDate dataFim);
    
    // Calcular total de horas trabalhadas por funcionário em um período
    @Query("SELECT COALESCE(SUM(f.horasTrabalhadas), 0) FROM Frequencia f " +
           "WHERE f.funcionario.id = :funcionarioId " +
           "AND f.data BETWEEN :dataInicio AND :dataFim AND f.status = 'P'")
    Double sumHorasTrabalhadasByFuncionarioAndPeriodo(@Param("funcionarioId") Long funcionarioId,
                                                     @Param("dataInicio") LocalDate dataInicio,
                                                     @Param("dataFim") LocalDate dataFim);
    
    // Calcular total de horas extras por funcionário em um período
    @Query("SELECT COALESCE(SUM(f.horasExtras), 0) FROM Frequencia f " +
           "WHERE f.funcionario.id = :funcionarioId " +
           "AND f.data BETWEEN :dataInicio AND :dataFim AND f.status = 'P'")
    Double sumHorasExtrasByFuncionarioAndPeriodo(@Param("funcionarioId") Long funcionarioId,
                                                @Param("dataInicio") LocalDate dataInicio,
                                                @Param("dataFim") LocalDate dataFim);
    
    // Buscar frequências de todos os funcionários em uma data específica
    @Query("SELECT f FROM Frequencia f WHERE f.data = :data ORDER BY f.funcionario.nome")
    List<Frequencia> findByData(@Param("data") LocalDate data);
    
    // Relatório de frequência por departamento em um período
    @Query("SELECT f FROM Frequencia f WHERE f.funcionario.departamento = :departamento " +
           "AND f.data BETWEEN :dataInicio AND :dataFim ORDER BY f.funcionario.nome, f.data")
    List<Frequencia> findByDepartamentoAndPeriodo(@Param("departamento") String departamento,
                                                  @Param("dataInicio") LocalDate dataInicio,
                                                  @Param("dataFim") LocalDate dataFim);
    
    // Verificar se já existe registro para funcionário em uma data
    boolean existsByFuncionarioAndData(Funcionario funcionario, LocalDate data);
}
