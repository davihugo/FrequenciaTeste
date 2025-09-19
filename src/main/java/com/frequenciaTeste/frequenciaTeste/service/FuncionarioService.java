package com.frequenciaTeste.frequenciaTeste.service;

import com.frequenciaTeste.frequenciaTeste.entity.Funcionario;
import com.frequenciaTeste.frequenciaTeste.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class FuncionarioService {
    
    @Autowired
    private FuncionarioRepository funcionarioRepository;
    
    // Criar novo funcionário
    public Funcionario criarFuncionario(Funcionario funcionario) {
        // Verificar se matrícula já existe
        if (funcionario.getMatricula() != null && 
            funcionarioRepository.existsByMatricula(funcionario.getMatricula())) {
            throw new RuntimeException("Matrícula já existe: " + funcionario.getMatricula());
        }
        
        funcionario.setDataCadastro(LocalDateTime.now());
        funcionario.setDataAlteracao(LocalDateTime.now());
        funcionario.setAtivo(true);
        
        return funcionarioRepository.save(funcionario);
    }
    
    // Buscar funcionário por ID
    public Optional<Funcionario> buscarPorId(Long id) {
        return funcionarioRepository.findById(id);
    }
    
    // Buscar funcionário por matrícula
    public Optional<Funcionario> buscarPorMatricula(String matricula) {
        return funcionarioRepository.findByMatricula(matricula);
    }
    
    // Listar todos os funcionários ativos
    public List<Funcionario> listarFuncionariosAtivos() {
        return funcionarioRepository.findByAtivoTrue();
    }
    
    // Buscar funcionários por nome
    public List<Funcionario> buscarPorNome(String nome) {
        return funcionarioRepository.findByNomeContainingIgnoreCase(nome);
    }
    
    // Buscar funcionários por departamento
    public List<Funcionario> buscarPorDepartamento(String departamento) {
        return funcionarioRepository.findByDepartamentoAndAtivoTrue(departamento);
    }
    
    // Buscar funcionários por cargo
    public List<Funcionario> buscarPorCargo(String cargo) {
        return funcionarioRepository.findByCargoAndAtivoTrue(cargo);
    }
    
    // Buscar funcionários por múltiplos critérios
    public List<Funcionario> buscarPorCriterios(String nome, String departamento, String cargo) {
        return funcionarioRepository.findByCriterios(nome, departamento, cargo);
    }
    
    // Atualizar funcionário
    public Funcionario atualizarFuncionario(Long id, Funcionario funcionarioAtualizado) {
        Optional<Funcionario> funcionarioExistente = funcionarioRepository.findById(id);
        
        if (funcionarioExistente.isEmpty()) {
            throw new RuntimeException("Funcionário não encontrado com ID: " + id);
        }
        
        Funcionario funcionario = funcionarioExistente.get();
        
        // Verificar se a nova matrícula já existe (se foi alterada)
        if (funcionarioAtualizado.getMatricula() != null && 
            !funcionarioAtualizado.getMatricula().equals(funcionario.getMatricula()) &&
            funcionarioRepository.existsByMatricula(funcionarioAtualizado.getMatricula())) {
            throw new RuntimeException("Matrícula já existe: " + funcionarioAtualizado.getMatricula());
        }
        
        // Atualizar campos
        if (funcionarioAtualizado.getNome() != null) {
            funcionario.setNome(funcionarioAtualizado.getNome());
        }
        if (funcionarioAtualizado.getCargo() != null) {
            funcionario.setCargo(funcionarioAtualizado.getCargo());
        }
        if (funcionarioAtualizado.getDepartamento() != null) {
            funcionario.setDepartamento(funcionarioAtualizado.getDepartamento());
        }
        if (funcionarioAtualizado.getMatricula() != null) {
            funcionario.setMatricula(funcionarioAtualizado.getMatricula());
        }
        if (funcionarioAtualizado.getEmail() != null) {
            funcionario.setEmail(funcionarioAtualizado.getEmail());
        }
        if (funcionarioAtualizado.getDataAdmissao() != null) {
            funcionario.setDataAdmissao(funcionarioAtualizado.getDataAdmissao());
        }
        
        funcionario.setDataAlteracao(LocalDateTime.now());
        
        return funcionarioRepository.save(funcionario);
    }
    
    // Desativar funcionário (soft delete)
    public void desativarFuncionario(Long id) {
        Optional<Funcionario> funcionario = funcionarioRepository.findById(id);
        
        if (funcionario.isEmpty()) {
            throw new RuntimeException("Funcionário não encontrado com ID: " + id);
        }
        
        Funcionario func = funcionario.get();
        func.setAtivo(false);
        func.setDataAlteracao(LocalDateTime.now());
        
        funcionarioRepository.save(func);
    }
    
    // Reativar funcionário
    public void reativarFuncionario(Long id) {
        Optional<Funcionario> funcionario = funcionarioRepository.findById(id);
        
        if (funcionario.isEmpty()) {
            throw new RuntimeException("Funcionário não encontrado com ID: " + id);
        }
        
        Funcionario func = funcionario.get();
        func.setAtivo(true);
        func.setDataAlteracao(LocalDateTime.now());
        
        funcionarioRepository.save(func);
    }
    
    // Deletar funcionário permanentemente
    public void deletarFuncionario(Long id) {
        if (!funcionarioRepository.existsById(id)) {
            throw new RuntimeException("Funcionário não encontrado com ID: " + id);
        }
        
        funcionarioRepository.deleteById(id);
    }
    
    // Listar todos os funcionários (incluindo inativos)
    public List<Funcionario> listarTodosFuncionarios() {
        return funcionarioRepository.findAll();
    }
}
