package com.frequenciaTeste.frequenciaTeste.controller;

import com.frequenciaTeste.frequenciaTeste.dto.FuncionarioDTO;
import com.frequenciaTeste.frequenciaTeste.entity.Funcionario;
import com.frequenciaTeste.frequenciaTeste.service.FuncionarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/funcionarios")
@CrossOrigin(origins = "*")
public class FuncionarioController {
    
    @Autowired
    private FuncionarioService funcionarioService;
    
    // Criar funcionário
    @PostMapping
    public ResponseEntity<?> criarFuncionario(@RequestBody FuncionarioDTO funcionarioDTO) {
        try {
            System.out.println("Dados recebidos: " + funcionarioDTO.toString());
            System.out.println("Data de admissão: " + funcionarioDTO.getDataAdmissao());
            
            // Converter DTO para Entity
            Funcionario funcionario = new Funcionario();
            funcionario.setNome(funcionarioDTO.getNome());
            funcionario.setCargo(funcionarioDTO.getCargo());
            funcionario.setDepartamento(funcionarioDTO.getDepartamento());
            funcionario.setMatricula(funcionarioDTO.getMatricula());
            funcionario.setEmail(funcionarioDTO.getEmail());
            funcionario.setDataAdmissao(funcionarioDTO.getDataAdmissao());
            funcionario.setAtivo(true);
            funcionario.setDataCadastro(LocalDateTime.now());
            funcionario.setDataAlteracao(LocalDateTime.now());
            
            Funcionario novoFuncionario = funcionarioService.criarFuncionario(funcionario);
            return ResponseEntity.status(HttpStatus.CREATED).body(novoFuncionario);
        } catch (RuntimeException e) {
            System.err.println("Erro ao criar funcionário: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Erro inesperado ao criar funcionário: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Erro inesperado: " + e.getMessage());
        }
    }
    
    // Listar todos os funcionários ativos
    @GetMapping
    public ResponseEntity<List<Funcionario>> listarFuncionarios() {
        List<Funcionario> funcionarios = funcionarioService.listarFuncionariosAtivos();
        return ResponseEntity.ok(funcionarios);
    }
    
    // Listar todos os funcionários (incluindo inativos)
    @GetMapping("/todos")
    public ResponseEntity<List<Funcionario>> listarTodosFuncionarios() {
        List<Funcionario> funcionarios = funcionarioService.listarTodosFuncionarios();
        return ResponseEntity.ok(funcionarios);
    }
    
    // Buscar funcionário por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarFuncionarioPorId(@PathVariable Long id) {
        Optional<Funcionario> funcionario = funcionarioService.buscarPorId(id);
        if (funcionario.isPresent()) {
            return ResponseEntity.ok(funcionario.get());
        }
        return ResponseEntity.notFound().build();
    }
    
    // Buscar funcionário por matrícula
    @GetMapping("/matricula/{matricula}")
    public ResponseEntity<?> buscarFuncionarioPorMatricula(@PathVariable String matricula) {
        Optional<Funcionario> funcionario = funcionarioService.buscarPorMatricula(matricula);
        if (funcionario.isPresent()) {
            return ResponseEntity.ok(funcionario.get());
        }
        return ResponseEntity.notFound().build();
    }
    
    // Buscar funcionários por nome
    @GetMapping("/buscar")
    public ResponseEntity<List<Funcionario>> buscarFuncionarios(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) String departamento,
            @RequestParam(required = false) String cargo) {
        
        List<Funcionario> funcionarios;
        
        if (nome != null && !nome.trim().isEmpty()) {
            funcionarios = funcionarioService.buscarPorNome(nome);
        } else if (departamento != null && !departamento.trim().isEmpty()) {
            funcionarios = funcionarioService.buscarPorDepartamento(departamento);
        } else if (cargo != null && !cargo.trim().isEmpty()) {
            funcionarios = funcionarioService.buscarPorCargo(cargo);
        } else {
            funcionarios = funcionarioService.buscarPorCriterios(nome, departamento, cargo);
        }
        
        return ResponseEntity.ok(funcionarios);
    }
    
    // Atualizar funcionário
    @PutMapping("/{id}")
    public ResponseEntity<?> atualizarFuncionario(@PathVariable Long id, @RequestBody FuncionarioDTO funcionarioDTO) {
        try {
            // Converter DTO para Entity
            Funcionario funcionario = new Funcionario();
            funcionario.setNome(funcionarioDTO.getNome());
            funcionario.setCargo(funcionarioDTO.getCargo());
            funcionario.setDepartamento(funcionarioDTO.getDepartamento());
            funcionario.setMatricula(funcionarioDTO.getMatricula());
            funcionario.setEmail(funcionarioDTO.getEmail());
            funcionario.setDataAdmissao(funcionarioDTO.getDataAdmissao());
            
            Funcionario funcionarioAtualizado = funcionarioService.atualizarFuncionario(id, funcionario);
            return ResponseEntity.ok(funcionarioAtualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        }
    }
    
    // Desativar funcionário
    @PatchMapping("/{id}/desativar")
    public ResponseEntity<?> desativarFuncionario(@PathVariable Long id) {
        try {
            funcionarioService.desativarFuncionario(id);
            return ResponseEntity.ok().body("Funcionário desativado com sucesso");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        }
    }
    
    // Reativar funcionário
    @PatchMapping("/{id}/reativar")
    public ResponseEntity<?> reativarFuncionario(@PathVariable Long id) {
        try {
            funcionarioService.reativarFuncionario(id);
            return ResponseEntity.ok().body("Funcionário reativado com sucesso");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        }
    }
    
    // Deletar funcionário permanentemente
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletarFuncionario(@PathVariable Long id) {
        try {
            funcionarioService.deletarFuncionario(id);
            return ResponseEntity.ok().body("Funcionário deletado com sucesso");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        }
    }
}
