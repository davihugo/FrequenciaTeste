package com.frequenciaTeste.frequenciaTeste.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Entity
@Table(name = "frequencia")
public class Frequencia {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "funcionario_id", nullable = false)
    @JsonIgnore
    private Funcionario funcionario;
    
    // Campo transiente para receber funcionarioId no JSON
    @Transient
    @JsonProperty("funcionarioId")
    private Long funcionarioId;
    
    @Column(nullable = false)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate data;
    
    @Column(length = 50)
    private String status; // 'P' (presente), 'F' (faltou), 'A' (atestado), 'L' (licença), 'FJ' (falta justificada)
    
    @Column(name = "hora_entrada")
    @JsonFormat(pattern = "HH:mm")
    private LocalTime horaEntrada;
    
    @Column(name = "hora_saida")
    @JsonFormat(pattern = "HH:mm")
    private LocalTime horaSaida;
    
    @Column(name = "hora_almoco_saida")
    @JsonFormat(pattern = "HH:mm")
    private LocalTime horaAlmocoSaida;
    
    @Column(name = "hora_almoco_retorno")
    @JsonFormat(pattern = "HH:mm")
    private LocalTime horaAlmocoRetorno;
    
    @Column(columnDefinition = "TEXT")
    private String observacao;
    
    @Column(name = "horas_trabalhadas")
    private Double horasTrabalhadas;
    
    @Column(name = "horas_extras")
    private Double horasExtras;
    
    @Column(name = "data_cadastro")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dataCadastro;
    
    @Column(name = "data_alteracao")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dataAlteracao;
    
    // Constructors
    public Frequencia() {
        this.dataCadastro = LocalDateTime.now();
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public Frequencia(Funcionario funcionario, LocalDate data, String status) {
        this();
        this.funcionario = funcionario;
        this.data = data;
        this.status = status;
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
    
    public Long getFuncionarioId() {
        // Se funcionarioId não foi definido, mas temos o funcionario, retorna o ID do funcionario
        if (funcionarioId == null && funcionario != null) {
            return funcionario.getId();
        }
        return funcionarioId;
    }
    
    public void setFuncionarioId(Long funcionarioId) {
        this.funcionarioId = funcionarioId;
    }
    
    public LocalDate getData() {
        return data;
    }
    
    public void setData(LocalDate data) {
        this.data = data;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public LocalTime getHoraEntrada() {
        return horaEntrada;
    }
    
    public void setHoraEntrada(LocalTime horaEntrada) {
        this.horaEntrada = horaEntrada;
        this.dataAlteracao = LocalDateTime.now();
        calcularHorasTrabalhadas();
    }
    
    public LocalTime getHoraSaida() {
        return horaSaida;
    }
    
    public void setHoraSaida(LocalTime horaSaida) {
        this.horaSaida = horaSaida;
        this.dataAlteracao = LocalDateTime.now();
        calcularHorasTrabalhadas();
    }
    
    public LocalTime getHoraAlmocoSaida() {
        return horaAlmocoSaida;
    }
    
    public void setHoraAlmocoSaida(LocalTime horaAlmocoSaida) {
        this.horaAlmocoSaida = horaAlmocoSaida;
        this.dataAlteracao = LocalDateTime.now();
        calcularHorasTrabalhadas();
    }
    
    public LocalTime getHoraAlmocoRetorno() {
        return horaAlmocoRetorno;
    }
    
    public void setHoraAlmocoRetorno(LocalTime horaAlmocoRetorno) {
        this.horaAlmocoRetorno = horaAlmocoRetorno;
        this.dataAlteracao = LocalDateTime.now();
        calcularHorasTrabalhadas();
    }
    
    public String getObservacao() {
        return observacao;
    }
    
    public void setObservacao(String observacao) {
        this.observacao = observacao;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public Double getHorasTrabalhadas() {
        return horasTrabalhadas;
    }
    
    public void setHorasTrabalhadas(Double horasTrabalhadas) {
        this.horasTrabalhadas = horasTrabalhadas;
    }
    
    public Double getHorasExtras() {
        return horasExtras;
    }
    
    public void setHorasExtras(Double horasExtras) {
        this.horasExtras = horasExtras;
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
    
    // Método para calcular horas trabalhadas automaticamente
    private void calcularHorasTrabalhadas() {
        if (horaEntrada != null && horaSaida != null) {
            double horas = java.time.Duration.between(horaEntrada, horaSaida).toMinutes() / 60.0;
            
            // Subtrair tempo de almoço se informado
            if (horaAlmocoSaida != null && horaAlmocoRetorno != null) {
                double horasAlmoco = java.time.Duration.between(horaAlmocoSaida, horaAlmocoRetorno).toMinutes() / 60.0;
                horas -= horasAlmoco;
            }
            
            this.horasTrabalhadas = Math.max(0, horas);
            
            // Calcular horas extras (considerando 8h como jornada padrão)
            this.horasExtras = Math.max(0, this.horasTrabalhadas - 8.0);
        }
    }
}
