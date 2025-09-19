package com.frequenciaTeste.frequenciaTeste.controller;

import com.frequenciaTeste.frequenciaTeste.entity.FrequenciaResumoMensal;
import com.frequenciaTeste.frequenciaTeste.service.ResumoMensalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/resumo-mensal")
@CrossOrigin(origins = "*")
public class ResumoMensalController {

    @Autowired
    private ResumoMensalService resumoMensalService;

    /**
     * Calcula resumo mensal para um funcionário específico
     * GET /api/resumo-mensal/calcular/{funcionarioId}/{ano}/{mes}
     */
    @GetMapping("/calcular/{funcionarioId}/{ano}/{mes}")
    public ResponseEntity<FrequenciaResumoMensal> calcularResumoMensal(
            @PathVariable Long funcionarioId,
            @PathVariable Integer ano,
            @PathVariable Integer mes) {
        
        FrequenciaResumoMensal resumo = resumoMensalService.calcularResumoMensal(funcionarioId, ano, mes);
        return ResponseEntity.ok(resumo);
    }

    /**
     * Calcula resumo mensal para todos os funcionários
     * POST /api/resumo-mensal/calcular-todos/{ano}/{mes}
     */
    @PostMapping("/calcular-todos/{ano}/{mes}")
    public ResponseEntity<List<FrequenciaResumoMensal>> calcularResumoMensalTodos(
            @PathVariable Integer ano,
            @PathVariable Integer mes) {
        
        List<FrequenciaResumoMensal> resumos = resumoMensalService.calcularResumoMensalTodos(ano, mes);
        return ResponseEntity.ok(resumos);
    }

    /**
     * Busca resumo mensal específico
     * GET /api/resumo-mensal/{funcionarioId}/{ano}/{mes}
     */
    @GetMapping("/{funcionarioId}/{ano}/{mes}")
    public ResponseEntity<FrequenciaResumoMensal> buscarResumoMensal(
            @PathVariable Long funcionarioId,
            @PathVariable Integer ano,
            @PathVariable Integer mes) {
        
        Optional<FrequenciaResumoMensal> resumo = resumoMensalService.buscarResumoMensal(funcionarioId, ano, mes);
        return resumo.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Busca todos os resumos de um mês
     * GET /api/resumo-mensal/{ano}/{mes}
     */
    @GetMapping("/{ano}/{mes}")
    public ResponseEntity<List<FrequenciaResumoMensal>> buscarResumosMes(
            @PathVariable Integer ano,
            @PathVariable Integer mes) {
        
        List<FrequenciaResumoMensal> resumos = resumoMensalService.buscarResumosMes(ano, mes);
        return ResponseEntity.ok(resumos);
    }

    /**
     * Busca ranking de presença do mês
     * GET /api/resumo-mensal/ranking/{ano}/{mes}
     */
    @GetMapping("/ranking/{ano}/{mes}")
    public ResponseEntity<List<FrequenciaResumoMensal>> buscarRankingPresenca(
            @PathVariable Integer ano,
            @PathVariable Integer mes) {
        
        List<FrequenciaResumoMensal> ranking = resumoMensalService.buscarRankingPresenca(ano, mes);
        return ResponseEntity.ok(ranking);
    }

    /**
     * Busca funcionários com baixa presença
     * GET /api/resumo-mensal/baixa-presenca/{ano}/{mes}?percentual=85.0
     */
    @GetMapping("/baixa-presenca/{ano}/{mes}")
    public ResponseEntity<List<FrequenciaResumoMensal>> buscarBaixaPresenca(
            @PathVariable Integer ano,
            @PathVariable Integer mes,
            @RequestParam(defaultValue = "85.0") BigDecimal percentual) {
        
        List<FrequenciaResumoMensal> funcionarios = resumoMensalService.buscarBaixaPresenca(ano, mes, percentual);
        return ResponseEntity.ok(funcionarios);
    }

    /**
     * Busca estatísticas por departamento
     * GET /api/resumo-mensal/estatisticas-departamento/{ano}/{mes}
     */
    @GetMapping("/estatisticas-departamento/{ano}/{mes}")
    public ResponseEntity<List<Map<String, Object>>> buscarEstatisticasDepartamento(
            @PathVariable Integer ano,
            @PathVariable Integer mes) {
        
        List<Map<String, Object>> estatisticas = resumoMensalService.buscarEstatisticasDepartamento(ano, mes);
        return ResponseEntity.ok(estatisticas);
    }

    /**
     * Busca top performers do mês
     * GET /api/resumo-mensal/top-performers/{ano}/{mes}
     */
    @GetMapping("/top-performers/{ano}/{mes}")
    public ResponseEntity<List<FrequenciaResumoMensal>> buscarTopPerformers(
            @PathVariable Integer ano,
            @PathVariable Integer mes) {
        
        List<FrequenciaResumoMensal> topPerformers = resumoMensalService.buscarTopPerformers(ano, mes);
        return ResponseEntity.ok(topPerformers);
    }

    /**
     * Busca funcionários que precisam de atenção
     * GET /api/resumo-mensal/atencao/{ano}/{mes}
     */
    @GetMapping("/atencao/{ano}/{mes}")
    public ResponseEntity<List<FrequenciaResumoMensal>> buscarFuncionariosAtencao(
            @PathVariable Integer ano,
            @PathVariable Integer mes) {
        
        List<FrequenciaResumoMensal> funcionarios = resumoMensalService.buscarFuncionariosAtencao(ano, mes);
        return ResponseEntity.ok(funcionarios);
    }

    /**
     * Fecha o mês para um funcionário específico
     * PUT /api/resumo-mensal/fechar/{funcionarioId}/{ano}/{mes}
     */
    @PutMapping("/fechar/{funcionarioId}/{ano}/{mes}")
    public ResponseEntity<FrequenciaResumoMensal> fecharMesFuncionario(
            @PathVariable Long funcionarioId,
            @PathVariable Integer ano,
            @PathVariable Integer mes) {
        
        try {
            FrequenciaResumoMensal resumo = resumoMensalService.fecharMesFuncionario(funcionarioId, ano, mes);
            return ResponseEntity.ok(resumo);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Fecha o mês para todos os funcionários
     * PUT /api/resumo-mensal/fechar-todos/{ano}/{mes}
     */
    @PutMapping("/fechar-todos/{ano}/{mes}")
    public ResponseEntity<List<FrequenciaResumoMensal>> fecharMesTodos(
            @PathVariable Integer ano,
            @PathVariable Integer mes) {
        
        List<FrequenciaResumoMensal> resumos = resumoMensalService.fecharMesTodos(ano, mes);
        return ResponseEntity.ok(resumos);
    }

    /**
     * Reabre o mês para alterações
     * PUT /api/resumo-mensal/reabrir/{ano}/{mes}
     */
    @PutMapping("/reabrir/{ano}/{mes}")
    public ResponseEntity<Void> reabrirMes(
            @PathVariable Integer ano,
            @PathVariable Integer mes) {
        
        try {
            resumoMensalService.reabrirMes(ano, mes);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Busca distribuição de presença por faixas
     * GET /api/resumo-mensal/distribuicao-presenca/{ano}/{mes}
     */
    @GetMapping("/distribuicao-presenca/{ano}/{mes}")
    public ResponseEntity<List<Map<String, Object>>> buscarDistribuicaoPresenca(
            @PathVariable Integer ano,
            @PathVariable Integer mes) {
        
        List<Map<String, Object>> distribuicao = resumoMensalService.buscarDistribuicaoPresenca(ano, mes);
        return ResponseEntity.ok(distribuicao);
    }

    /**
     * Busca comparação mensal para um funcionário
     * GET /api/resumo-mensal/comparacao/{funcionarioId}/{ano}/{mesInicio}/{mesFim}
     */
    @GetMapping("/comparacao/{funcionarioId}/{ano}/{mesInicio}/{mesFim}")
    public ResponseEntity<List<FrequenciaResumoMensal>> buscarComparacaoMensal(
            @PathVariable Long funcionarioId,
            @PathVariable Integer ano,
            @PathVariable Integer mesInicio,
            @PathVariable Integer mesFim) {
        
        List<FrequenciaResumoMensal> comparacao = resumoMensalService.buscarComparacaoMensal(funcionarioId, ano, mesInicio, mesFim);
        return ResponseEntity.ok(comparacao);
    }

    /**
     * Verifica se pode alterar frequência no mês
     * GET /api/resumo-mensal/pode-alterar/{ano}/{mes}
     */
    @GetMapping("/pode-alterar/{ano}/{mes}")
    public ResponseEntity<Map<String, Boolean>> podeAlterarFrequencia(
            @PathVariable Integer ano,
            @PathVariable Integer mes) {
        
        boolean podeAlterar = resumoMensalService.podeAlterarFrequencia(ano, mes);
        return ResponseEntity.ok(Map.of("podeAlterar", podeAlterar));
    }

    /**
     * Busca resumos pendentes de fechamento
     * GET /api/resumo-mensal/pendentes
     */
    @GetMapping("/pendentes")
    public ResponseEntity<List<FrequenciaResumoMensal>> buscarResumosPendentes() {
        List<FrequenciaResumoMensal> pendentes = resumoMensalService.buscarResumosPendentes();
        return ResponseEntity.ok(pendentes);
    }

    /**
     * Busca resumo do funcionário para o ano atual
     * GET /api/resumo-mensal/funcionario/{funcionarioId}/ano-atual
     */
    @GetMapping("/funcionario/{funcionarioId}/ano-atual")
    public ResponseEntity<List<FrequenciaResumoMensal>> buscarResumoAnoAtual(
            @PathVariable Long funcionarioId) {
        
        int anoAtual = java.time.LocalDate.now().getYear();
        List<FrequenciaResumoMensal> resumos = resumoMensalService.buscarComparacaoMensal(funcionarioId, anoAtual, 1, 12);
        return ResponseEntity.ok(resumos);
    }

    /**
     * Dashboard com resumo executivo do mês
     * GET /api/resumo-mensal/dashboard/{ano}/{mes}
     */
    @GetMapping("/dashboard/{ano}/{mes}")
    public ResponseEntity<Map<String, Object>> buscarDashboard(
            @PathVariable Integer ano,
            @PathVariable Integer mes) {
        
        try {
            // Buscar dados para o dashboard
            List<FrequenciaResumoMensal> resumos = resumoMensalService.buscarResumosMes(ano, mes);
            List<Map<String, Object>> estatisticasDept = resumoMensalService.buscarEstatisticasDepartamento(ano, mes);
            List<Map<String, Object>> distribuicao = resumoMensalService.buscarDistribuicaoPresenca(ano, mes);
            List<FrequenciaResumoMensal> topPerformers = resumoMensalService.buscarTopPerformers(ano, mes);
            List<FrequenciaResumoMensal> atencao = resumoMensalService.buscarFuncionariosAtencao(ano, mes);
            
            // Calcular métricas gerais
            double mediaPresenca = resumos.stream()
                .mapToDouble(r -> r.getPercentualPresenca().doubleValue())
                .average()
                .orElse(0.0);
            
            long totalFuncionarios = resumos.size();
            long funcionariosBaixaPresenca = resumos.stream()
                .filter(r -> r.getPercentualPresenca().compareTo(BigDecimal.valueOf(85)) < 0)
                .count();
            
            BigDecimal totalHorasTrabalhadas = resumos.stream()
                .map(FrequenciaResumoMensal::getTotalHorasTrabalhadas)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
            
            Map<String, Object> dashboard = Map.of(
                "resumoGeral", Map.of(
                    "totalFuncionarios", totalFuncionarios,
                    "mediaPresenca", mediaPresenca,
                    "funcionariosBaixaPresenca", funcionariosBaixaPresenca,
                    "totalHorasTrabalhadas", totalHorasTrabalhadas
                ),
                "estatisticasDepartamento", estatisticasDept,
                "distribuicaoPresenca", distribuicao,
                "topPerformers", topPerformers,
                "funcionariosAtencao", atencao
            );
            
            return ResponseEntity.ok(dashboard);
            
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
