package com.frequenciaTeste.frequenciaTeste.repository;

import com.frequenciaTeste.frequenciaTeste.entity.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {
    
    // Buscar funcionários ativos
    List<Funcionario> findByAtivoTrue();
    
    // Buscar por matrícula
    Optional<Funcionario> findByMatricula(String matricula);
    
    // Buscar por nome (case insensitive)
    @Query("SELECT f FROM Funcionario f WHERE LOWER(f.nome) LIKE LOWER(CONCAT('%', :nome, '%')) AND f.ativo = true")
    List<Funcionario> findByNomeContainingIgnoreCase(@Param("nome") String nome);
    
    // Buscar por departamento
    List<Funcionario> findByDepartamentoAndAtivoTrue(String departamento);
    
    // Buscar por cargo
    List<Funcionario> findByCargoAndAtivoTrue(String cargo);
    
    // Verificar se matrícula já existe
    boolean existsByMatricula(String matricula);
    
    // Buscar funcionários por múltiplos critérios
    @Query("SELECT f FROM Funcionario f WHERE " +
           "(:nome IS NULL OR LOWER(f.nome) LIKE LOWER(CONCAT('%', :nome, '%'))) AND " +
           "(:departamento IS NULL OR f.departamento = :departamento) AND " +
           "(:cargo IS NULL OR f.cargo = :cargo) AND " +
           "f.ativo = true")
    List<Funcionario> findByCriterios(@Param("nome") String nome, 
                                     @Param("departamento") String departamento, 
                                     @Param("cargo") String cargo);
}
