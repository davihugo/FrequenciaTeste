package com.frequenciaTeste.frequenciaTeste.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "frequencia_resumo_mensal")
public class FrequenciaResumoMensal {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "funcionario_id", nullable = false)
    private Funcionario funcionario;
    
    @Column(nullable = false)
    private Integer ano;
    
    @Column(nullable = false)
    private Integer mes;
    
    // Estatísticas do mês
    @Column(name = "total_dias_uteis")
    private Integer totalDiasUteis = 0;
    
    @Column(name = "total_presencas")
    private Integer totalPresencas = 0;
    
    @Column(name = "total_faltas")
    private Integer totalFaltas = 0;
    
    @Column(name = "total_atestados")
    private Integer totalAtestados = 0;
    
    @Column(name = "total_licencas")
    private Integer totalLicencas = 0;
    
    @Column(name = "total_faltas_justificadas")
    private Integer totalFaltasJustificadas = 0;
    
    // Horas
    @Column(name = "total_horas_trabalhadas", precision = 8, scale = 2)
    private BigDecimal totalHorasTrabalhadas = BigDecimal.ZERO;
    
    @Column(name = "total_horas_extras", precision = 8, scale = 2)
    private BigDecimal totalHorasExtras = BigDecimal.ZERO;
    
    @Column(name = "media_horas_por_dia", precision = 5, scale = 2)
    private BigDecimal mediaHorasPorDia = BigDecimal.ZERO;
    
    // Percentuais
    @Column(name = "percentual_presenca", precision = 5, scale = 2)
    private BigDecimal percentualPresenca = BigDecimal.ZERO;
    
    @Column(name = "percentual_pontualidade", precision = 5, scale = 2)
    private BigDecimal percentualPontualidade = BigDecimal.ZERO;
    
    // Controle
    @Column(name = "data_fechamento")
    private LocalDateTime dataFechamento;
    
    @Column(name = "status_fechamento", length = 20)
    private String statusFechamento = "ABERTO"; // ABERTO, FECHADO, REVISAO
    
    @Column(columnDefinition = "TEXT")
    private String observacoes;
    
    // Auditoria
    @Column(name = "data_cadastro")
    private LocalDateTime dataCadastro;
    
    @Column(name = "data_alteracao")
    private LocalDateTime dataAlteracao;
    
    // Constructors
    public FrequenciaResumoMensal() {
        this.dataCadastro = LocalDateTime.now();
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public FrequenciaResumoMensal(Funcionario funcionario, Integer ano, Integer mes) {
        this();
        this.funcionario = funcionario;
        this.ano = ano;
        this.mes = mes;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Funcionario getFuncionario() {
        return funcionario;
    }
    
    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public Integer getAno() {
        return ano;
    }
    
    public void setAno(Integer ano) {
        this.ano = ano;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public Integer getMes() {
        return mes;
    }
    
    public void setMes(Integer mes) {
        this.mes = mes;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public Integer getTotalDiasUteis() {
        return totalDiasUteis;
    }
    
    public void setTotalDiasUteis(Integer totalDiasUteis) {
        this.totalDiasUteis = totalDiasUteis;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public Integer getTotalPresencas() {
        return totalPresencas;
    }
    
    public void setTotalPresencas(Integer totalPresencas) {
        this.totalPresencas = totalPresencas;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public Integer getTotalFaltas() {
        return totalFaltas;
    }
    
    public void setTotalFaltas(Integer totalFaltas) {
        this.totalFaltas = totalFaltas;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public Integer getTotalAtestados() {
        return totalAtestados;
    }
    
    public void setTotalAtestados(Integer totalAtestados) {
        this.totalAtestados = totalAtestados;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public Integer getTotalLicencas() {
        return totalLicencas;
    }
    
    public void setTotalLicencas(Integer totalLicencas) {
        this.totalLicencas = totalLicencas;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public Integer getTotalFaltasJustificadas() {
        return totalFaltasJustificadas;
    }
    
    public void setTotalFaltasJustificadas(Integer totalFaltasJustificadas) {
        this.totalFaltasJustificadas = totalFaltasJustificadas;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public BigDecimal getTotalHorasTrabalhadas() {
        return totalHorasTrabalhadas;
    }
    
    public void setTotalHorasTrabalhadas(BigDecimal totalHorasTrabalhadas) {
        this.totalHorasTrabalhadas = totalHorasTrabalhadas;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public BigDecimal getTotalHorasExtras() {
        return totalHorasExtras;
    }
    
    public void setTotalHorasExtras(BigDecimal totalHorasExtras) {
        this.totalHorasExtras = totalHorasExtras;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public BigDecimal getMediaHorasPorDia() {
        return mediaHorasPorDia;
    }
    
    public void setMediaHorasPorDia(BigDecimal mediaHorasPorDia) {
        this.mediaHorasPorDia = mediaHorasPorDia;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public BigDecimal getPercentualPresenca() {
        return percentualPresenca;
    }
    
    public void setPercentualPresenca(BigDecimal percentualPresenca) {
        this.percentualPresenca = percentualPresenca;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public BigDecimal getPercentualPontualidade() {
        return percentualPontualidade;
    }
    
    public void setPercentualPontualidade(BigDecimal percentualPontualidade) {
        this.percentualPontualidade = percentualPontualidade;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public LocalDateTime getDataFechamento() {
        return dataFechamento;
    }
    
    public void setDataFechamento(LocalDateTime dataFechamento) {
        this.dataFechamento = dataFechamento;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public String getStatusFechamento() {
        return statusFechamento;
    }
    
    public void setStatusFechamento(String statusFechamento) {
        this.statusFechamento = statusFechamento;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public String getObservacoes() {
        return observacoes;
    }
    
    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }
    
    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }
    
    public LocalDateTime getDataAlteracao() {
        return dataAlteracao;
    }
    
    public void setDataAlteracao(LocalDateTime dataAlteracao) {
        this.dataAlteracao = dataAlteracao;
    }
    
    // Métodos utilitários
    public boolean isFechado() {
        return "FECHADO".equals(statusFechamento);
    }
    
    public void fechar() {
        this.statusFechamento = "FECHADO";
        this.dataFechamento = LocalDateTime.now();
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public void reabrir() {
        this.statusFechamento = "ABERTO";
        this.dataFechamento = null;
        this.dataAlteracao = LocalDateTime.now();
    }
}
