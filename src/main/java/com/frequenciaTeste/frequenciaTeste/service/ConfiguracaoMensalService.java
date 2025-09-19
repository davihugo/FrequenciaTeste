package com.frequenciaTeste.frequenciaTeste.service;

import com.frequenciaTeste.frequenciaTeste.entity.ConfiguracaoMensal;
import com.frequenciaTeste.frequenciaTeste.repository.ConfiguracaoMensalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ConfiguracaoMensalService {

    @Autowired
    private ConfiguracaoMensalRepository configuracaoRepository;

    /**
     * Busca configuração de um mês específico
     */
    public Optional<ConfiguracaoMensal> buscarConfiguracao(Integer ano, Integer mes) {
        return configuracaoRepository.findByAnoAndMes(ano, mes);
    }

    /**
     * Cria ou atualiza configuração mensal
     */
    public ConfiguracaoMensal salvarConfiguracao(ConfiguracaoMensal configuracao) {
        return configuracaoRepository.save(configuracao);
    }

    /**
     * Cria configuração padrão para um mês
     */
    public ConfiguracaoMensal criarConfiguracaoPadrao(Integer ano, Integer mes) {
        // Verificar se já existe
        Optional<ConfiguracaoMensal> existente = buscarConfiguracao(ano, mes);
        if (existente.isPresent()) {
            return existente.get();
        }

        ConfiguracaoMensal config = new ConfiguracaoMensal(ano, mes);
        
        // Calcular dias úteis do mês
        YearMonth yearMonth = YearMonth.of(ano, mes);
        int diasUteis = calcularDiasUteis(yearMonth);
        
        config.setDiasUteis(diasUteis);
        config.setCargaHorariaPadrao(BigDecimal.valueOf(8.0));
        config.setToleranciaAtrasoMinutos(10);
        
        // Definir prazos
        LocalDate proximoMes = yearMonth.plusMonths(1).atDay(5);
        config.setDataLimiteLancamento(proximoMes);
        config.setDataFechamentoFolha(proximoMes.plusDays(5));
        
        return configuracaoRepository.save(config);
    }

    /**
     * Busca todas as configurações de um ano
     */
    public List<ConfiguracaoMensal> buscarConfiguracoesPorAno(Integer ano) {
        return configuracaoRepository.findByAnoOrderByMes(ano);
    }

    /**
     * Busca meses abertos para alteração
     */
    public List<ConfiguracaoMensal> buscarMesesAbertos() {
        return configuracaoRepository.findMesesAbertos();
    }

    /**
     * Busca meses fechados
     */
    public List<ConfiguracaoMensal> buscarMesesFechados() {
        return configuracaoRepository.findMesesFechados();
    }

    /**
     * Verifica se pode alterar frequência em um mês
     */
    public boolean podeAlterarFrequencia(Integer ano, Integer mes) {
        return configuracaoRepository.findMesPermiteAlteracao(ano, mes, LocalDate.now()).isPresent();
    }

    /**
     * Busca meses com prazo de lançamento vencido
     */
    public List<ConfiguracaoMensal> buscarMesesComPrazoVencido() {
        return configuracaoRepository.findMesesComPrazoVencido(LocalDate.now());
    }

    /**
     * Busca próximos fechamentos de folha
     */
    public List<ConfiguracaoMensal> buscarProximosFechamentos(int diasAntecedencia) {
        LocalDate hoje = LocalDate.now();
        LocalDate dataLimite = hoje.plusDays(diasAntecedencia);
        
        return configuracaoRepository.findProximosFechamentos(hoje, dataLimite);
    }

    /**
     * Fecha um mês
     */
    public ConfiguracaoMensal fecharMes(Integer ano, Integer mes) {
        ConfiguracaoMensal config = buscarConfiguracao(ano, mes)
            .orElseThrow(() -> new RuntimeException("Configuração do mês não encontrada"));
        
        config.fecharMes();
        return configuracaoRepository.save(config);
    }

    /**
     * Reabre um mês
     */
    public ConfiguracaoMensal reabrirMes(Integer ano, Integer mes) {
        ConfiguracaoMensal config = buscarConfiguracao(ano, mes)
            .orElseThrow(() -> new RuntimeException("Configuração do mês não encontrada"));
        
        config.reabrirMes();
        return configuracaoRepository.save(config);
    }

    /**
     * Atualiza prazo de lançamento
     */
    public ConfiguracaoMensal atualizarPrazoLancamento(Integer ano, Integer mes, LocalDate novoPrazo) {
        ConfiguracaoMensal config = buscarConfiguracao(ano, mes)
            .orElseThrow(() -> new RuntimeException("Configuração do mês não encontrada"));
        
        if (config.isFechado()) {
            throw new RuntimeException("Não é possível alterar prazo de mês fechado");
        }
        
        config.setDataLimiteLancamento(novoPrazo);
        return configuracaoRepository.save(config);
    }

    /**
     * Atualiza data de fechamento da folha
     */
    public ConfiguracaoMensal atualizarDataFechamentoFolha(Integer ano, Integer mes, LocalDate novaData) {
        ConfiguracaoMensal config = buscarConfiguracao(ano, mes)
            .orElseThrow(() -> new RuntimeException("Configuração do mês não encontrada"));
        
        config.setDataFechamentoFolha(novaData);
        return configuracaoRepository.save(config);
    }

    /**
     * Adiciona feriado ao mês
     */
    public ConfiguracaoMensal adicionarFeriado(Integer ano, Integer mes, LocalDate dataFeriado) {
        ConfiguracaoMensal config = buscarConfiguracao(ano, mes)
            .orElse(criarConfiguracaoPadrao(ano, mes));
        
        if (config.getFeriados() == null) {
            config.setFeriados(List.of(dataFeriado));
        } else {
            config.getFeriados().add(dataFeriado);
        }
        
        // Recalcular dias úteis
        YearMonth yearMonth = YearMonth.of(ano, mes);
        int diasUteis = calcularDiasUteis(yearMonth, config.getFeriados());
        config.setDiasUteis(diasUteis);
        
        return configuracaoRepository.save(config);
    }

    /**
     * Remove feriado do mês
     */
    public ConfiguracaoMensal removerFeriado(Integer ano, Integer mes, LocalDate dataFeriado) {
        ConfiguracaoMensal config = buscarConfiguracao(ano, mes)
            .orElseThrow(() -> new RuntimeException("Configuração do mês não encontrada"));
        
        if (config.getFeriados() != null) {
            config.getFeriados().remove(dataFeriado);
            
            // Recalcular dias úteis
            YearMonth yearMonth = YearMonth.of(ano, mes);
            int diasUteis = calcularDiasUteis(yearMonth, config.getFeriados());
            config.setDiasUteis(diasUteis);
        }
        
        return configuracaoRepository.save(config);
    }

    /**
     * Atualiza tolerância de atraso
     */
    public ConfiguracaoMensal atualizarToleranciaAtraso(Integer ano, Integer mes, Integer minutosTolerancia) {
        ConfiguracaoMensal config = buscarConfiguracao(ano, mes)
            .orElse(criarConfiguracaoPadrao(ano, mes));
        
        config.setToleranciaAtrasoMinutos(minutosTolerancia);
        return configuracaoRepository.save(config);
    }

    /**
     * Deleta configuração
     */
    public void deletarConfiguracao(Integer ano, Integer mes) {
        ConfiguracaoMensal config = buscarConfiguracao(ano, mes)
            .orElseThrow(() -> new RuntimeException("Configuração do mês não encontrada"));
        
        if (config.isFechado()) {
            throw new RuntimeException("Não é possível deletar configuração de mês fechado");
        }
        
        configuracaoRepository.delete(config);
    }

    // Métodos auxiliares privados

    private int calcularDiasUteis(YearMonth yearMonth) {
        return calcularDiasUteis(yearMonth, List.of());
    }

    private int calcularDiasUteis(YearMonth yearMonth, List<LocalDate> feriados) {
        int diasUteis = 0;
        LocalDate data = yearMonth.atDay(1);
        LocalDate ultimoDia = yearMonth.atEndOfMonth();
        
        while (!data.isAfter(ultimoDia)) {
            // Segunda a sexta (1-5), excluindo feriados
            if (data.getDayOfWeek().getValue() <= 5 && 
                (feriados == null || !feriados.contains(data))) {
                diasUteis++;
            }
            data = data.plusDays(1);
        }
        
        return diasUteis;
    }
}
