package com.frequenciaTeste.frequenciaTeste.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "frequencia_servidor", 
       uniqueConstraints = @UniqueConstraint(columnNames = {"funcionario_id", "data"}))
public class FrequenciaServidor {
    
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
    
    @Column(nullable = false, length = 1)
    private String status; // P = Presente, F = Falta, A = Atestado, L = Licença, FJ = Falta Justificada
    
    @Column(length = 500)
    private String observacao;
    
    @Column(name = "data_cadastro")
    private LocalDateTime dataCadastro;
    
    @Column(name = "data_alteracao")
    private LocalDateTime dataAlteracao;
    
    // Constructors
    public FrequenciaServidor() {
        this.dataCadastro = LocalDateTime.now();
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public FrequenciaServidor(Funcionario funcionario, LocalDate data, String status) {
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
    
    public String getObservacao() {
        return observacao;
    }
    
    public void setObservacao(String observacao) {
        this.observacao = observacao;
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
    
    @Override
    public String toString() {
        return "FrequenciaServidor{" +
                "id=" + id +
                ", funcionarioId=" + getFuncionarioId() +
                ", data=" + data +
                ", status='" + status + '\'' +
                ", observacao='" + observacao + '\'' +
                ", dataCadastro=" + dataCadastro +
                ", dataAlteracao=" + dataAlteracao +
                '}';
    }
}
