package com.frequenciaTeste.frequenciaTeste.repository;

import com.frequenciaTeste.frequenciaTeste.entity.FrequenciaServidor;
import com.frequenciaTeste.frequenciaTeste.entity.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface FrequenciaServidorRepository extends JpaRepository<FrequenciaServidor, Long> {
    
    // Verificar se já existe registro para funcionário em uma data específica
    boolean existsByFuncionarioAndData(Funcionario funcionario, LocalDate data);
    
    // Buscar por funcionário e data
    Optional<FrequenciaServidor> findByFuncionarioAndData(Funcionario funcionario, LocalDate data);
    
    // Buscar todas as frequências de um funcionário
    List<FrequenciaServidor> findByFuncionarioOrderByDataDesc(Funcionario funcionario);
    
    // Buscar frequências por período
    List<FrequenciaServidor> findByDataBetweenOrderByDataDesc(LocalDate dataInicio, LocalDate dataFim);
    
    // Buscar frequências de um funcionário por período
    List<FrequenciaServidor> findByFuncionarioAndDataBetweenOrderByDataDesc(
        Funcionario funcionario, LocalDate dataInicio, LocalDate dataFim);
    
    // Buscar frequências por data específica
    List<FrequenciaServidor> findByDataOrderByFuncionarioNome(LocalDate data);
    
    // Buscar frequências por status
    List<FrequenciaServidor> findByStatusOrderByDataDesc(String status);
    
    // Buscar frequências por status e período
    List<FrequenciaServidor> findByStatusAndDataBetweenOrderByDataDesc(
        String status, LocalDate dataInicio, LocalDate dataFim);
    
    // Contar frequências por status em um período
    @Query("SELECT COUNT(f) FROM FrequenciaServidor f WHERE f.status = :status AND f.data BETWEEN :dataInicio AND :dataFim")
    Long countByStatusAndDataBetween(@Param("status") String status, 
                                   @Param("dataInicio") LocalDate dataInicio, 
                                   @Param("dataFim") LocalDate dataFim);
    
    // Buscar frequências por funcionário e status
    List<FrequenciaServidor> findByFuncionarioAndStatusOrderByDataDesc(Funcionario funcionario, String status);
    
    // Relatório mensal por funcionário
    @Query("SELECT f FROM FrequenciaServidor f WHERE f.funcionario = :funcionario " +
           "AND YEAR(f.data) = :ano AND MONTH(f.data) = :mes ORDER BY f.data")
    List<FrequenciaServidor> findByFuncionarioAndMesAno(@Param("funcionario") Funcionario funcionario,
                                                       @Param("mes") int mes,
                                                       @Param("ano") int ano);
    
    // Estatísticas por funcionário em um período
    @Query("SELECT f.status, COUNT(f) FROM FrequenciaServidor f " +
           "WHERE f.funcionario = :funcionario AND f.data BETWEEN :dataInicio AND :dataFim " +
           "GROUP BY f.status")
    List<Object[]> getEstatisticasByFuncionarioAndPeriodo(@Param("funcionario") Funcionario funcionario,
                                                         @Param("dataInicio") LocalDate dataInicio,
                                                         @Param("dataFim") LocalDate dataFim);
    
    // Buscar últimas frequências (para dashboard)
    @Query("SELECT f FROM FrequenciaServidor f ORDER BY f.dataAlteracao DESC")
    List<FrequenciaServidor> findTop10ByOrderByDataAlteracaoDesc();
}
