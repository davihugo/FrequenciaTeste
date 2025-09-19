package com.frequenciaTeste.frequenciaTeste.controller;

import com.frequenciaTeste.frequenciaTeste.entity.FrequenciaServidor;
import com.frequenciaTeste.frequenciaTeste.service.FrequenciaServidorService;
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
@RequestMapping("/api/frequencia-servidores")
@CrossOrigin(origins = "*")
public class FrequenciaServidorController {
    
    @Autowired
    private FrequenciaServidorService frequenciaServidorService;
    
    // Registrar frequência de servidor
    @PostMapping
    public ResponseEntity<?> registrarFrequencia(@RequestBody FrequenciaServidor frequencia) {
        try {
            System.out.println("Registrando frequência servidor: " + frequencia.toString());
            FrequenciaServidor novaFrequencia = frequenciaServidorService.registrarFrequencia(frequencia);
            return ResponseEntity.status(HttpStatus.CREATED).body(novaFrequencia);
        } catch (RuntimeException e) {
            System.err.println("Erro ao registrar frequência servidor: " + e.getMessage());
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Erro inesperado ao registrar frequência servidor: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Erro inesperado: " + e.getMessage());
        }
    }
    
    // Listar todas as frequências
    @GetMapping
    public ResponseEntity<List<FrequenciaServidor>> listarFrequencias() {
        List<FrequenciaServidor> frequencias = frequenciaServidorService.listarTodas();
        return ResponseEntity.ok(frequencias);
    }
    
    // Buscar frequência por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarFrequenciaPorId(@PathVariable Long id) {
        Optional<FrequenciaServidor> frequencia = frequenciaServidorService.buscarPorId(id);
        if (frequencia.isPresent()) {
            return ResponseEntity.ok(frequencia.get());
        }
        return ResponseEntity.notFound().build();
    }
    
    // Buscar frequências por data específica
    @GetMapping("/data/{data}")
    public ResponseEntity<List<FrequenciaServidor>> buscarPorData(
            @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate data) {
        List<FrequenciaServidor> frequencias = frequenciaServidorService.buscarPorData(data);
        return ResponseEntity.ok(frequencias);
    }
    
    // Buscar frequências por período
    @GetMapping("/periodo")
    public ResponseEntity<List<FrequenciaServidor>> buscarPorPeriodo(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate dataInicio,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate dataFim) {
        List<FrequenciaServidor> frequencias = frequenciaServidorService.buscarPorPeriodo(dataInicio, dataFim);
        return ResponseEntity.ok(frequencias);
    }
    
    // Buscar frequências de um funcionário
    @GetMapping("/funcionario/{funcionarioId}")
    public ResponseEntity<?> buscarPorFuncionario(@PathVariable Long funcionarioId) {
        try {
            List<FrequenciaServidor> frequencias = frequenciaServidorService.buscarPorFuncionario(funcionarioId);
            return ResponseEntity.ok(frequencias);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        }
    }
    
    // Buscar frequências de um funcionário por período
    @GetMapping("/funcionario/{funcionarioId}/periodo")
    public ResponseEntity<?> buscarPorFuncionarioEPeriodo(
            @PathVariable Long funcionarioId,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate dataInicio,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate dataFim) {
        try {
            List<FrequenciaServidor> frequencias = frequenciaServidorService.buscarPorFuncionarioEPeriodo(
                funcionarioId, dataInicio, dataFim);
            return ResponseEntity.ok(frequencias);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        }
    }
    
    // Relatório mensal de um funcionário
    @GetMapping("/funcionario/{funcionarioId}/mensal")
    public ResponseEntity<?> relatorioMensal(
            @PathVariable Long funcionarioId,
            @RequestParam int mes,
            @RequestParam int ano) {
        try {
            List<FrequenciaServidor> frequencias = frequenciaServidorService.relatorioMensal(funcionarioId, mes, ano);
            return ResponseEntity.ok(frequencias);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        }
    }
    
    // Estatísticas de um funcionário por período
    @GetMapping("/funcionario/{funcionarioId}/estatisticas")
    public ResponseEntity<?> estatisticasFuncionario(
            @PathVariable Long funcionarioId,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate dataInicio,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate dataFim) {
        try {
            Map<String, Object> estatisticas = frequenciaServidorService.estatisticasFuncionario(
                funcionarioId, dataInicio, dataFim);
            return ResponseEntity.ok(estatisticas);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        }
    }
    
    // Buscar frequências por status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<FrequenciaServidor>> buscarPorStatus(@PathVariable String status) {
        List<FrequenciaServidor> frequencias = frequenciaServidorService.buscarPorStatus(status);
        return ResponseEntity.ok(frequencias);
    }
    
    // Estatísticas gerais por período
    @GetMapping("/estatisticas")
    public ResponseEntity<Map<String, Object>> estatisticasGerais(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate dataInicio,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate dataFim) {
        Map<String, Object> estatisticas = frequenciaServidorService.estatisticasGerais(dataInicio, dataFim);
        return ResponseEntity.ok(estatisticas);
    }
    
    // Buscar últimas frequências (para dashboard)
    @GetMapping("/ultimas")
    public ResponseEntity<List<FrequenciaServidor>> buscarUltimasFrequencias() {
        List<FrequenciaServidor> frequencias = frequenciaServidorService.buscarUltimasFrequencias();
        return ResponseEntity.ok(frequencias);
    }
    
    // Buscar grade mensal para lançamento em lote
    @GetMapping("/grade-mensal")
    public ResponseEntity<?> buscarGradeMensal(
            @RequestParam int mes,
            @RequestParam int ano) {
        try {
            Map<String, Object> gradeMensal = frequenciaServidorService.buscarGradeMensal(mes, ano);
            return ResponseEntity.ok(gradeMensal);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        }
    }
    
    // Salvar frequências em lote
    @PostMapping("/lote")
    public ResponseEntity<?> salvarFrequenciasLote(@RequestBody List<FrequenciaServidor> frequencias) {
        try {
            List<FrequenciaServidor> frequenciasSalvas = frequenciaServidorService.salvarFrequenciasLote(frequencias);
            return ResponseEntity.ok(frequenciasSalvas);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erro ao salvar frequências: " + e.getMessage());
        }
    }
    
    // Relatórios
    
    /**
     * Relatório mensal de frequência de servidores
     * GET /api/frequencia-servidores/relatorio/mensal?mes=X&ano=Y
     */
    @GetMapping("/relatorio/mensal")
    public ResponseEntity<?> relatorioMensal(
            @RequestParam int mes,
            @RequestParam int ano) {
        try {
            Map<String, Object> relatorio = frequenciaServidorService.relatorioMensal(mes, ano);
            return ResponseEntity.ok(relatorio);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erro ao gerar relatório mensal: " + e.getMessage());
        }
    }

    /**
     * Relatório por período
     * GET /api/frequencia-servidores/relatorio/periodo?dataInicio=YYYY-MM-DD&dataFim=YYYY-MM-DD
     */
    @GetMapping("/relatorio/periodo")
    public ResponseEntity<?> relatorioPorPeriodo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataInicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataFim) {
        try {
            Map<String, Object> relatorio = frequenciaServidorService.relatorioPorPeriodo(dataInicio, dataFim);
            return ResponseEntity.ok(relatorio);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erro ao gerar relatório por período: " + e.getMessage());
        }
    }

    /**
     * Relatório por funcionário específico
     * GET /api/frequencia-servidores/relatorio/funcionario/{funcionarioId}?dataInicio=YYYY-MM-DD&dataFim=YYYY-MM-DD
     */
    @GetMapping("/relatorio/funcionario/{funcionarioId}")
    public ResponseEntity<?> relatorioPorFuncionario(
            @PathVariable Long funcionarioId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataInicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataFim) {
        try {
            Map<String, Object> relatorio = frequenciaServidorService.relatorioPorFuncionario(funcionarioId, dataInicio, dataFim);
            return ResponseEntity.ok(relatorio);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erro ao gerar relatório do funcionário: " + e.getMessage());
        }
    }
    
    // Atualizar frequência
    @PutMapping("/{id}")
    public ResponseEntity<?> atualizarFrequencia(@PathVariable Long id, @RequestBody FrequenciaServidor frequencia) {
        try {
            FrequenciaServidor frequenciaAtualizada = frequenciaServidorService.atualizarFrequencia(id, frequencia);
            return ResponseEntity.ok(frequenciaAtualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        }
    }
    
    // Deletar frequência
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletarFrequencia(@PathVariable Long id) {
        try {
            frequenciaServidorService.deletarFrequencia(id);
            return ResponseEntity.ok().body("Frequência deletada com sucesso");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erro: " + e.getMessage());
        }
    }
}
