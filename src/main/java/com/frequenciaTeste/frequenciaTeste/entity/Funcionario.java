package com.frequenciaTeste.frequenciaTeste.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "funcionario")
public class Funcionario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 255)
    private String nome;
    
    @Column(length = 100)
    private String cargo;
    
    @Column(length = 100)
    private String departamento;
    
    @Column(unique = true, length = 20)
    private String matricula;
    
    @Column(length = 100)
    private String email;
    
    @Column(name = "data_admissao")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataAdmissao;
    
    @Column(name = "data_cadastro")
    private LocalDateTime dataCadastro;
    
    @Column(name = "data_alteracao")
    private LocalDateTime dataAlteracao;
    
    @Column(nullable = false)
    private Boolean ativo = true;
    
    @OneToMany(mappedBy = "funcionario", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Frequencia> frequencias;
    
    // Constructors
    public Funcionario() {
        this.dataCadastro = LocalDateTime.now();
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public Funcionario(String nome, String cargo, String departamento, String matricula) {
        this();
        this.nome = nome;
        this.cargo = cargo;
        this.departamento = departamento;
        this.matricula = matricula;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public String getCargo() {
        return cargo;
    }
    
    public void setCargo(String cargo) {
        this.cargo = cargo;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public String getDepartamento() {
        return departamento;
    }
    
    public void setDepartamento(String departamento) {
        this.departamento = departamento;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public String getMatricula() {
        return matricula;
    }
    
    public void setMatricula(String matricula) {
        this.matricula = matricula;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public LocalDate getDataAdmissao() {
        return dataAdmissao;
    }
    
    public void setDataAdmissao(LocalDate dataAdmissao) {
        this.dataAdmissao = dataAdmissao;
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
    
    public Boolean getAtivo() {
        return ativo;
    }
    
    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
        this.dataAlteracao = LocalDateTime.now();
    }
    
    public List<Frequencia> getFrequencias() {
        return frequencias;
    }
    
    public void setFrequencias(List<Frequencia> frequencias) {
        this.frequencias = frequencias;
    }
    
    @Override
    public String toString() {
        return "Funcionario{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", cargo='" + cargo + '\'' +
                ", departamento='" + departamento + '\'' +
                ", matricula='" + matricula + '\'' +
                ", email='" + email + '\'' +
                ", dataAdmissao=" + dataAdmissao +
                ", dataCadastro=" + dataCadastro +
                ", dataAlteracao=" + dataAlteracao +
                ", ativo=" + ativo +
                '}';
    }
}
