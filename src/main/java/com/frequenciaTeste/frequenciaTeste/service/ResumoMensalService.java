package com.frequenciaTeste.frequenciaTeste.service;

import com.frequenciaTeste.frequenciaTeste.entity.*;
import com.frequenciaTeste.frequenciaTeste.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class ResumoMensalService {

    @Autowired
    private FrequenciaResumoMensalRepository resumoRepository;
    
    @Autowired
    private ConfiguracaoMensalRepository configuracaoRepository;
    
    @Autowired
    private FrequenciaRepository frequenciaRepository;
    
    @Autowired
    private FuncionarioRepository funcionarioRepository;

    /**
     * Calcula e atualiza o resumo mensal para um funcionário específico
     */
    public FrequenciaResumoMensal calcularResumoMensal(Long funcionarioId, Integer ano, Integer mes) {
        Funcionario funcionario = funcionarioRepository.findById(funcionarioId)
            .orElseThrow(() -> new RuntimeException("Funcionário não encontrado: " + funcionarioId));
        
        // Buscar ou criar resumo mensal
        FrequenciaResumoMensal resumo = resumoRepository
            .findByFuncionarioAndAnoAndMes(funcionario, ano, mes)
            .orElse(new FrequenciaResumoMensal(funcionario, ano, mes));
        
        // Buscar configuração do mês
        ConfiguracaoMensal config = configuracaoRepository.findByAnoAndMes(ano, mes)
            .orElse(criarConfiguracaoPadrao(ano, mes));
        
        // Buscar frequências do mês
        LocalDate dataInicio = LocalDate.of(ano, mes, 1);
        LocalDate dataFim = YearMonth.of(ano, mes).atEndOfMonth();
        
        List<Frequencia> frequencias = frequenciaRepository
            .findByFuncionarioAndPeriodo(funcionario.getId(), dataInicio, dataFim);
        
        // Calcular estatísticas
        calcularEstatisticas(resumo, frequencias, config);
        
        return resumoRepository.save(resumo);
    }
    
    /**
     * Calcula resumo para todos os funcionários de um mês
     */
    public List<FrequenciaResumoMensal> calcularResumoMensalTodos(Integer ano, Integer mes) {
        List<Funcionario> funcionarios = funcionarioRepository.findByAtivoTrue();
        
        return funcionarios.stream()
            .map(f -> calcularResumoMensal(f.getId(), ano, mes))
            .collect(Collectors.toList());
    }
    
    /**
     * Busca resumo mensal específico
     */
    public Optional<FrequenciaResumoMensal> buscarResumoMensal(Long funcionarioId, Integer ano, Integer mes) {
        List<FrequenciaResumoMensal> resultados = resumoRepository.findByFuncionarioIdAndAnoAndMes(funcionarioId, ano, mes);
        return resultados.isEmpty() ? Optional.empty() : Optional.of(resultados.get(0));
    }
    
    /**
     * Busca todos os resumos de um mês
     */
    public List<FrequenciaResumoMensal> buscarResumosMes(Integer ano, Integer mes) {
        return resumoRepository.findByAnoAndMes(ano, mes);
    }
    
    /**
     * Busca ranking de presença do mês
     */
    public List<FrequenciaResumoMensal> buscarRankingPresenca(Integer ano, Integer mes) {
        return resumoRepository.findRankingPresencaPorMes(ano, mes);
    }
    
    /**
     * Busca funcionários com baixa presença
     */
    public List<FrequenciaResumoMensal> buscarBaixaPresenca(Integer ano, Integer mes, BigDecimal percentualMinimo) {
        return resumoRepository.findFuncionariosBaixaPresenca(ano, mes, percentualMinimo);
    }
    
    /**
     * Busca estatísticas por departamento
     */
    public List<Map<String, Object>> buscarEstatisticasDepartamento(Integer ano, Integer mes) {
        List<Object[]> resultados = resumoRepository.findEstatisticasPorDepartamento(ano, mes);
        
        return resultados.stream()
            .map(row -> Map.of(
                "departamento", row[0],
                "mediaPresenca", row[1],
                "mediaHoras", row[2],
                "totalFuncionarios", row[3]
            ))
            .collect(Collectors.toList());
    }
    
    /**
     * Busca top performers do mês
     */
    public List<FrequenciaResumoMensal> buscarTopPerformers(Integer ano, Integer mes) {
        return resumoRepository.findTopPerformers(ano, mes);
    }
    
    /**
     * Busca funcionários que precisam de atenção
     */
    public List<FrequenciaResumoMensal> buscarFuncionariosAtencao(Integer ano, Integer mes) {
        return resumoRepository.findFuncionariosAtencao(ano, mes);
    }
    
    
    public FrequenciaResumoMensal fecharMesFuncionario(Long funcionarioId, Integer ano, Integer mes) {
        FrequenciaResumoMensal resumo = buscarResumoMensal(funcionarioId, ano, mes)
            .orElseThrow(() -> new RuntimeException("Resumo mensal não encontrado"));
        
        resumo.fechar();
        return resumoRepository.save(resumo);
    }
    
    public List<FrequenciaResumoMensal> fecharMesTodos(Integer ano, Integer mes) {
        List<FrequenciaResumoMensal> resumos = buscarResumosMes(ano, mes);
        
        resumos.forEach(FrequenciaResumoMensal::fechar);
        
        // Atualizar configuração do mês
        ConfiguracaoMensal config = configuracaoRepository.findByAnoAndMes(ano, mes)
            .orElse(criarConfiguracaoPadrao(ano, mes));
        config.fecharMes();
        configuracaoRepository.save(config);
        
        return resumoRepository.saveAll(resumos);
    }
    
    public void reabrirMes(Integer ano, Integer mes) {
        ConfiguracaoMensal config = configuracaoRepository.findByAnoAndMes(ano, mes)
            .orElseThrow(() -> new RuntimeException("Configuração do mês não encontrada"));
        config.reabrirMes();
        configuracaoRepository.save(config);
        
        List<FrequenciaResumoMensal> resumos = buscarResumosMes(ano, mes);
        resumos.forEach(FrequenciaResumoMensal::reabrir);
        resumoRepository.saveAll(resumos);
    }
    
    /**
     * Busca distribuição de presença por faixas
     */
    public List<Map<String, Object>> buscarDistribuicaoPresenca(Integer ano, Integer mes) {
        List<Object[]> resultados = resumoRepository.findDistribuicaoPresenca(ano, mes);
        
        return resultados.stream()
            .map(row -> Map.of(
                "faixa", row[0],
                "quantidade", row[1]
            ))
            .collect(Collectors.toList());
    }
    
    /**
     * Busca comparação mensal para um funcionário
     */
    public List<FrequenciaResumoMensal> buscarComparacaoMensal(Long funcionarioId, Integer ano, Integer mesInicio, Integer mesFim) {
        return resumoRepository.findComparacaoMensal(funcionarioId, ano, mesInicio, mesFim);
    }
    
    /**
     * Verifica se pode alterar frequência no mês
     */
    public boolean podeAlterarFrequencia(Integer ano, Integer mes) {
        return configuracaoRepository.findMesPermiteAlteracao(ano, mes, LocalDate.now()).isPresent();
    }
    
    /**
     * Busca resumos pendentes de fechamento
     */
    public List<FrequenciaResumoMensal> buscarResumosPendentes() {
        return resumoRepository.findResumosPendentes();
    }
    
    // Métodos privados auxiliares
    
    private void calcularEstatisticas(FrequenciaResumoMensal resumo, List<Frequencia> frequencias, ConfiguracaoMensal config) {
        // Contar por status
        Map<String, Long> contagemStatus = frequencias.stream()
            .collect(Collectors.groupingBy(Frequencia::getStatus, Collectors.counting()));
        
        resumo.setTotalPresencas(contagemStatus.getOrDefault("P", 0L).intValue());
        resumo.setTotalFaltas(contagemStatus.getOrDefault("F", 0L).intValue());
        resumo.setTotalAtestados(contagemStatus.getOrDefault("A", 0L).intValue());
        resumo.setTotalLicencas(contagemStatus.getOrDefault("L", 0L).intValue());
        resumo.setTotalFaltasJustificadas(contagemStatus.getOrDefault("FJ", 0L).intValue());
        
        // Calcular horas
        BigDecimal totalHoras = BigDecimal.ZERO;
        BigDecimal totalExtras = BigDecimal.ZERO;
        
        for (Frequencia freq : frequencias) {
            if (freq.getHorasTrabalhadas() != null) {
                totalHoras = totalHoras.add(BigDecimal.valueOf(freq.getHorasTrabalhadas()));
            }
            if (freq.getHorasExtras() != null) {
                totalExtras = totalExtras.add(BigDecimal.valueOf(freq.getHorasExtras()));
            }
        }
        
        resumo.setTotalHorasTrabalhadas(totalHoras);
        resumo.setTotalHorasExtras(totalExtras);
        
        // Calcular média de horas por dia
        int diasTrabalhados = resumo.getTotalPresencas();
        if (diasTrabalhados > 0) {
            BigDecimal media = totalHoras.divide(BigDecimal.valueOf(diasTrabalhados), 2, RoundingMode.HALF_UP);
            resumo.setMediaHorasPorDia(media);
        }
        
        // Calcular percentual de presença
        Integer diasUteis = config.getDiasUteis() != null ? config.getDiasUteis() : 22; // padrão
        resumo.setTotalDiasUteis(diasUteis);
        
        if (diasUteis > 0) {
            BigDecimal percentual = BigDecimal.valueOf(resumo.getTotalPresencas())
                .multiply(BigDecimal.valueOf(100))
                .divide(BigDecimal.valueOf(diasUteis), 2, RoundingMode.HALF_UP);
            resumo.setPercentualPresenca(percentual);
        }
        
        // Calcular pontualidade (simplificado - pode ser melhorado)
        long presencasPontuais = frequencias.stream()
            .filter(f -> "P".equals(f.getStatus()))
            .filter(f -> f.getHoraEntrada() != null)
            .filter(f -> f.getHoraEntrada().getHour() <= 8) // considera pontual até 8h
            .count();
        
        if (resumo.getTotalPresencas() > 0) {
            BigDecimal pontualidade = BigDecimal.valueOf(presencasPontuais)
                .multiply(BigDecimal.valueOf(100))
                .divide(BigDecimal.valueOf(resumo.getTotalPresencas()), 2, RoundingMode.HALF_UP);
            resumo.setPercentualPontualidade(pontualidade);
        }
    }
    
    private ConfiguracaoMensal criarConfiguracaoPadrao(Integer ano, Integer mes) {
        ConfiguracaoMensal config = new ConfiguracaoMensal(ano, mes);
        
        // Calcular dias úteis do mês (aproximado)
        YearMonth yearMonth = YearMonth.of(ano, mes);
        int diasMes = yearMonth.lengthOfMonth();
        int diasUteis = (int) (diasMes * 0.71); // aproximadamente 22 dias úteis
        
        config.setDiasUteis(diasUteis);
        config.setCargaHorariaPadrao(BigDecimal.valueOf(8.0));
        config.setToleranciaAtrasoMinutos(10);
        
        // Definir prazo limite como 5º dia útil do mês seguinte
        LocalDate proximoMes = yearMonth.plusMonths(1).atDay(7);
        config.setDataLimiteLancamento(proximoMes);
        config.setDataFechamentoFolha(proximoMes.plusDays(3));
        
        return configuracaoRepository.save(config);
    }
}
