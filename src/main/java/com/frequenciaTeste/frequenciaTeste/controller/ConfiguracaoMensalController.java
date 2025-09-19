package com.frequenciaTeste.frequenciaTeste.controller;

import com.frequenciaTeste.frequenciaTeste.entity.ConfiguracaoMensal;
import com.frequenciaTeste.frequenciaTeste.service.ConfiguracaoMensalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/configuracao-mensal")
@CrossOrigin(origins = "*")
public class ConfiguracaoMensalController {

    @Autowired
    private ConfiguracaoMensalService configuracaoService;

    /**
     * Busca configuração de um mês específico
     * GET /api/configuracao-mensal/{ano}/{mes}
     */
    @GetMapping("/{ano}/{mes}")
    public ResponseEntity<ConfiguracaoMensal> buscarConfiguracao(
            @PathVariable Integer ano,
            @PathVariable Integer mes) {
        
        Optional<ConfiguracaoMensal> config = configuracaoService.buscarConfiguracao(ano, mes);
        return config.map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Cria ou atualiza configuração mensal
     * POST /api/configuracao-mensal
     */
    @PostMapping
    public ResponseEntity<ConfiguracaoMensal> salvarConfiguracao(
            @RequestBody ConfiguracaoMensal configuracao) {
        
        try {
            ConfiguracaoMensal saved = configuracaoService.salvarConfiguracao(configuracao);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Cria configuração padrão para um mês
     * POST /api/configuracao-mensal/criar-padrao/{ano}/{mes}
     */
    @PostMapping("/criar-padrao/{ano}/{mes}")
    public ResponseEntity<ConfiguracaoMensal> criarConfiguracaoPadrao(
            @PathVariable Integer ano,
            @PathVariable Integer mes) {
        
        ConfiguracaoMensal config = configuracaoService.criarConfiguracaoPadrao(ano, mes);
        return ResponseEntity.ok(config);
    }

    /**
     * Busca todas as configurações de um ano
     * GET /api/configuracao-mensal/ano/{ano}
     */
    @GetMapping("/ano/{ano}")
    public ResponseEntity<List<ConfiguracaoMensal>> buscarConfiguracoesPorAno(
            @PathVariable Integer ano) {
        
        List<ConfiguracaoMensal> configuracoes = configuracaoService.buscarConfiguracoesPorAno(ano);
        return ResponseEntity.ok(configuracoes);
    }

    /**
     * Busca meses abertos para alteração
     * GET /api/configuracao-mensal/abertos
     */
    @GetMapping("/abertos")
    public ResponseEntity<List<ConfiguracaoMensal>> buscarMesesAbertos() {
        List<ConfiguracaoMensal> abertos = configuracaoService.buscarMesesAbertos();
        return ResponseEntity.ok(abertos);
    }

    /**
     * Busca meses fechados
     * GET /api/configuracao-mensal/fechados
     */
    @GetMapping("/fechados")
    public ResponseEntity<List<ConfiguracaoMensal>> buscarMesesFechados() {
        List<ConfiguracaoMensal> fechados = configuracaoService.buscarMesesFechados();
        return ResponseEntity.ok(fechados);
    }

    /**
     * Verifica se pode alterar frequência em um mês
     * GET /api/configuracao-mensal/pode-alterar/{ano}/{mes}
     */
    @GetMapping("/pode-alterar/{ano}/{mes}")
    public ResponseEntity<Map<String, Boolean>> podeAlterarFrequencia(
            @PathVariable Integer ano,
            @PathVariable Integer mes) {
        
        boolean podeAlterar = configuracaoService.podeAlterarFrequencia(ano, mes);
        return ResponseEntity.ok(Map.of("podeAlterar", podeAlterar));
    }

    /**
     * Busca meses com prazo de lançamento vencido
     * GET /api/configuracao-mensal/prazo-vencido
     */
    @GetMapping("/prazo-vencido")
    public ResponseEntity<List<ConfiguracaoMensal>> buscarMesesComPrazoVencido() {
        List<ConfiguracaoMensal> vencidos = configuracaoService.buscarMesesComPrazoVencido();
        return ResponseEntity.ok(vencidos);
    }

    /**
     * Busca próximos fechamentos de folha
     * GET /api/configuracao-mensal/proximos-fechamentos?dias=7
     */
    @GetMapping("/proximos-fechamentos")
    public ResponseEntity<List<ConfiguracaoMensal>> buscarProximosFechamentos(
            @RequestParam(defaultValue = "7") int dias) {
        
        List<ConfiguracaoMensal> proximos = configuracaoService.buscarProximosFechamentos(dias);
        return ResponseEntity.ok(proximos);
    }

    /**
     * Fecha um mês
     * PUT /api/configuracao-mensal/fechar/{ano}/{mes}
     */
    @PutMapping("/fechar/{ano}/{mes}")
    public ResponseEntity<ConfiguracaoMensal> fecharMes(
            @PathVariable Integer ano,
            @PathVariable Integer mes) {
        
        try {
            ConfiguracaoMensal config = configuracaoService.fecharMes(ano, mes);
            return ResponseEntity.ok(config);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Reabre um mês
     * PUT /api/configuracao-mensal/reabrir/{ano}/{mes}
     */
    @PutMapping("/reabrir/{ano}/{mes}")
    public ResponseEntity<ConfiguracaoMensal> reabrirMes(
            @PathVariable Integer ano,
            @PathVariable Integer mes) {
        
        try {
            ConfiguracaoMensal config = configuracaoService.reabrirMes(ano, mes);
            return ResponseEntity.ok(config);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Atualiza prazo de lançamento
     * PUT /api/configuracao-mensal/prazo-lancamento/{ano}/{mes}
     */
    @PutMapping("/prazo-lancamento/{ano}/{mes}")
    public ResponseEntity<ConfiguracaoMensal> atualizarPrazoLancamento(
            @PathVariable Integer ano,
            @PathVariable Integer mes,
            @RequestBody Map<String, String> request) {
        
        try {
            LocalDate novoPrazo = LocalDate.parse(request.get("novaData"));
            ConfiguracaoMensal config = configuracaoService.atualizarPrazoLancamento(ano, mes, novoPrazo);
            return ResponseEntity.ok(config);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Atualiza data de fechamento da folha
     * PUT /api/configuracao-mensal/fechamento-folha/{ano}/{mes}
     */
    @PutMapping("/fechamento-folha/{ano}/{mes}")
    public ResponseEntity<ConfiguracaoMensal> atualizarDataFechamentoFolha(
            @PathVariable Integer ano,
            @PathVariable Integer mes,
            @RequestBody Map<String, String> request) {
        
        try {
            LocalDate novaData = LocalDate.parse(request.get("novaData"));
            ConfiguracaoMensal config = configuracaoService.atualizarDataFechamentoFolha(ano, mes, novaData);
            return ResponseEntity.ok(config);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Adiciona feriado ao mês
     * POST /api/configuracao-mensal/feriado/{ano}/{mes}
     */
    @PostMapping("/feriado/{ano}/{mes}")
    public ResponseEntity<ConfiguracaoMensal> adicionarFeriado(
            @PathVariable Integer ano,
            @PathVariable Integer mes,
            @RequestBody Map<String, String> request) {
        
        try {
            LocalDate dataFeriado = LocalDate.parse(request.get("dataFeriado"));
            ConfiguracaoMensal config = configuracaoService.adicionarFeriado(ano, mes, dataFeriado);
            return ResponseEntity.ok(config);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Remove feriado do mês
     * DELETE /api/configuracao-mensal/feriado/{ano}/{mes}
     */
    @DeleteMapping("/feriado/{ano}/{mes}")
    public ResponseEntity<ConfiguracaoMensal> removerFeriado(
            @PathVariable Integer ano,
            @PathVariable Integer mes,
            @RequestBody Map<String, String> request) {
        
        try {
            LocalDate dataFeriado = LocalDate.parse(request.get("dataFeriado"));
            ConfiguracaoMensal config = configuracaoService.removerFeriado(ano, mes, dataFeriado);
            return ResponseEntity.ok(config);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Atualiza tolerância de atraso
     * PUT /api/configuracao-mensal/tolerancia-atraso/{ano}/{mes}
     */
    @PutMapping("/tolerancia-atraso/{ano}/{mes}")
    public ResponseEntity<ConfiguracaoMensal> atualizarToleranciaAtraso(
            @PathVariable Integer ano,
            @PathVariable Integer mes,
            @RequestBody Map<String, Integer> request) {
        
        try {
            Integer minutosTolerancia = request.get("minutosTolerancia");
            ConfiguracaoMensal config = configuracaoService.atualizarToleranciaAtraso(ano, mes, minutosTolerancia);
            return ResponseEntity.ok(config);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Deleta configuração
     * DELETE /api/configuracao-mensal/{ano}/{mes}
     */
    @DeleteMapping("/{ano}/{mes}")
    public ResponseEntity<Void> deletarConfiguracao(
            @PathVariable Integer ano,
            @PathVariable Integer mes) {
        
        try {
            configuracaoService.deletarConfiguracao(ano, mes);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Dashboard de configurações
     * GET /api/configuracao-mensal/dashboard
     */
    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> buscarDashboardConfiguracoes() {
        try {
            List<ConfiguracaoMensal> abertos = configuracaoService.buscarMesesAbertos();
            List<ConfiguracaoMensal> fechados = configuracaoService.buscarMesesFechados();
            List<ConfiguracaoMensal> vencidos = configuracaoService.buscarMesesComPrazoVencido();
            List<ConfiguracaoMensal> proximos = configuracaoService.buscarProximosFechamentos(7);
            
            Map<String, Object> dashboard = Map.of(
                "mesesAbertos", abertos,
                "mesesFechados", fechados,
                "prazosVencidos", vencidos,
                "proximosFechamentos", proximos,
                "resumo", Map.of(
                    "totalAbertos", abertos.size(),
                    "totalFechados", fechados.size(),
                    "totalVencidos", vencidos.size(),
                    "proximosVencimentos", proximos.size()
                )
            );
            
            return ResponseEntity.ok(dashboard);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
