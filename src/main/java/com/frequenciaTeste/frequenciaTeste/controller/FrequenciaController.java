package com.frequenciaTeste.frequenciaTeste.controller;

import com.frequenciaTeste.frequenciaTeste.entity.Frequencia;
import com.frequenciaTeste.frequenciaTeste.service.FrequenciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/frequencias")
@CrossOrigin(origins = "*")
public class FrequenciaController {
    
    @Autowired
    private FrequenciaService frequenciaService;
    
    // Listar todas as frequências
    @GetMapping
    public ResponseEntity<List<Frequencia>> listarFrequencias() {
        List<Frequencia> frequencias = frequenciaService.listarTodas();
        return ResponseEntity.ok(frequencias);
    }
    
    // Registrar frequência
    @PostMapping
    public ResponseEntity<?> registrarFrequencia(@RequestBody Frequencia frequencia) {
        try {
            Frequencia novaFrequencia = frequenciaService.registrarFrequencia(frequencia);
            return ResponseEntity.status(HttpStatus.CREATED).body(novaFrequencia);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        }
    }
    
    // Buscar frequência por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarFrequenciaPorId(@PathVariable Long id) {
        Optional<Frequencia> frequencia = frequenciaService.buscarPorId(id);
        if (frequencia.isPresent()) {
            return ResponseEntity.ok(frequencia.get());
        }
        return ResponseEntity.notFound().build();
    }
    
    // Buscar frequência por funcionário e data
    @GetMapping("/funcionario/{funcionarioId}/data/{data}")
    public ResponseEntity<?> buscarFrequenciaPorFuncionarioEData(
            @PathVariable Long funcionarioId,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data) {
        try {
            Optional<Frequencia> frequencia = frequenciaService.buscarPorFuncionarioEData(funcionarioId, data);
            if (frequencia.isPresent()) {
                return ResponseEntity.ok(frequencia.get());
            }
            return ResponseEntity.notFound().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        }
    }
    
    // Buscar frequências por período
    @GetMapping("/funcionario/{funcionarioId}/periodo")
    public ResponseEntity<?> buscarFrequenciasPorPeriodo(
            @PathVariable Long funcionarioId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataInicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataFim) {
        try {
            List<Frequencia> frequencias = frequenciaService.buscarPorPeriodo(funcionarioId, dataInicio, dataFim);
            return ResponseEntity.ok(frequencias);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        }
    }
    
    // Buscar frequências por mês e ano
    @GetMapping("/funcionario/{funcionarioId}/mes/{mes}/ano/{ano}")
    public ResponseEntity<?> buscarFrequenciasPorMesAno(
            @PathVariable Long funcionarioId,
            @PathVariable int mes,
            @PathVariable int ano) {
        try {
            List<Frequencia> frequencias = frequenciaService.buscarPorMesAno(funcionarioId, mes, ano);
            return ResponseEntity.ok(frequencias);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        }
    }
    
    // Buscar frequências por data (todos os funcionários)
    @GetMapping("/data/{data}")
    public ResponseEntity<List<Frequencia>> buscarFrequenciasPorData(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data) {
        List<Frequencia> frequencias = frequenciaService.buscarPorData(data);
        return ResponseEntity.ok(frequencias);
    }
    
    // Relatório mensal de frequência
    @GetMapping("/relatorio/funcionario/{funcionarioId}/mes/{mes}/ano/{ano}")
    public ResponseEntity<?> relatorioFrequenciaMensal(
            @PathVariable Long funcionarioId,
            @PathVariable int mes,
            @PathVariable int ano) {
        try {
            Map<String, Object> relatorio = frequenciaService.relatorioFrequenciaMensal(funcionarioId, mes, ano);
            return ResponseEntity.ok(relatorio);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        }
    }
    
    // Relatório por departamento
    @GetMapping("/relatorio/departamento/{departamento}")
    public ResponseEntity<List<Frequencia>> relatorioPorDepartamento(
            @PathVariable String departamento,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataInicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataFim) {
        List<Frequencia> frequencias = frequenciaService.relatorioPorDepartamento(departamento, dataInicio, dataFim);
        return ResponseEntity.ok(frequencias);
    }
    
    // Estatísticas de funcionário
    @GetMapping("/estatisticas/funcionario/{funcionarioId}")
    public ResponseEntity<?> estatisticasFuncionario(
            @PathVariable Long funcionarioId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataInicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataFim) {
        try {
            Map<String, Object> estatisticas = frequenciaService.estatisticasFuncionario(funcionarioId, dataInicio, dataFim);
            return ResponseEntity.ok(estatisticas);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        }
    }
    
    // Marcar presença rápida
    @PostMapping("/marcar-presenca")
    public ResponseEntity<?> marcarPresenca(
            @RequestParam Long funcionarioId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data) {
        try {
            Frequencia frequencia = frequenciaService.marcarPresenca(funcionarioId, data);
            return ResponseEntity.ok(frequencia);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        }
    }
    
    // Marcar falta
    @PostMapping("/marcar-falta")
    public ResponseEntity<?> marcarFalta(
            @RequestParam Long funcionarioId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data,
            @RequestParam(required = false) String observacao) {
        try {
            Frequencia frequencia = frequenciaService.marcarFalta(funcionarioId, data, observacao);
            return ResponseEntity.ok(frequencia);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        }
    }
    
    // Atualizar frequência
    @PutMapping("/{id}")
    public ResponseEntity<?> atualizarFrequencia(@PathVariable Long id, @RequestBody Frequencia frequencia) {
        try {
            Frequencia frequenciaAtualizada = frequenciaService.atualizarFrequencia(id, frequencia);
            return ResponseEntity.ok(frequenciaAtualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        }
    }
    
    // Deletar frequência
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletarFrequencia(@PathVariable Long id) {
        try {
            frequenciaService.deletarFrequencia(id);
            return ResponseEntity.ok().body("Frequência deletada com sucesso");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        }
    }
}
