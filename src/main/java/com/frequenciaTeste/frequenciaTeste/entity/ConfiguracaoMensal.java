package com.frequenciaTeste.frequenciaTeste.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "configuracao_mensal")
public class ConfiguracaoMensal {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private Integer ano;
    
    @Column(nullable = false)
    private Integer mes;
    
    @Column(name = "dias_uteis")
    private Integer diasUteis;
    
    @ElementCollection
    @CollectionTable(name = "feriados_mensais", joinColumns = @JoinColumn(name = "configuracao_id"))
    @Column(name = "data_feriado")
    private List<LocalDate> feriados;
    
    @Column(name = "data_limite_lancamento")
    private LocalDate dataLimiteLancamento;
    
    @Column(name = "data_fechamento_folha")
    private LocalDate dataFechamentoFolha;
    
    @Column(name = "carga_horaria_padrao", precision = 5, scale = 2)
    private java.math.BigDecimal cargaHorariaPadrao;
    
    @Column(name = "tolerancia_atraso_minutos")
    private Integer toleranciaAtrasoMinutos = 10;
    
    @Column(name = "status_mes", length = 20)
    private String statusMes = "ABERTO"; // ABERTO, FECHADO, PROCESSANDO
    
    @Column(columnDefinition = "TEXT")
    private String observacoes;
    
    // Auditoria
    @Column(name = "data_cadastro")
    private LocalDateTime dataCadastro;
    
    @Column(name = "data_alteracao")
    private LocalDateTime dataAlteracao;
    
    // Constructors
    public ConfiguracaoMensal() {
        this.dataCadastro = LocalDateTime.now();
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public ConfiguracaoMensal(Integer ano, Integer mes) {
        this();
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
    
    public Integer getDiasUteis() {
        return diasUteis;
    }
    
    public void setDiasUteis(Integer diasUteis) {
        this.diasUteis = diasUteis;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public List<LocalDate> getFeriados() {
        return feriados;
    }
    
    public void setFeriados(List<LocalDate> feriados) {
        this.feriados = feriados;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public LocalDate getDataLimiteLancamento() {
        return dataLimiteLancamento;
    }
    
    public void setDataLimiteLancamento(LocalDate dataLimiteLancamento) {
        this.dataLimiteLancamento = dataLimiteLancamento;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public LocalDate getDataFechamentoFolha() {
        return dataFechamentoFolha;
    }
    
    public void setDataFechamentoFolha(LocalDate dataFechamentoFolha) {
        this.dataFechamentoFolha = dataFechamentoFolha;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public java.math.BigDecimal getCargaHorariaPadrao() {
        return cargaHorariaPadrao;
    }
    
    public void setCargaHorariaPadrao(java.math.BigDecimal cargaHorariaPadrao) {
        this.cargaHorariaPadrao = cargaHorariaPadrao;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public Integer getToleranciaAtrasoMinutos() {
        return toleranciaAtrasoMinutos;
    }
    
    public void setToleranciaAtrasoMinutos(Integer toleranciaAtrasoMinutos) {
        this.toleranciaAtrasoMinutos = toleranciaAtrasoMinutos;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public String getStatusMes() {
        return statusMes;
    }
    
    public void setStatusMes(String statusMes) {
        this.statusMes = statusMes;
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
        return "FECHADO".equals(statusMes);
    }
    
    public boolean isProcessando() {
        return "PROCESSANDO".equals(statusMes);
    }
    
    public boolean podeAlterarFrequencia() {
        return "ABERTO".equals(statusMes) && 
               (dataLimiteLancamento == null || LocalDate.now().isBefore(dataLimiteLancamento));
    }
    
    public void fecharMes() {
        this.statusMes = "FECHADO";
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public void reabrirMes() {
        this.statusMes = "ABERTO";
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public void iniciarProcessamento() {
        this.statusMes = "PROCESSANDO";
        this.dataAlteracao = LocalDateTime.now();
    }
}
