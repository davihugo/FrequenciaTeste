package com.frequenciaTeste.frequenciaTeste.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;

public class FuncionarioDTO {
    
    private Long id;
    private String nome;
    private String cargo;
    private String departamento;
    private String matricula;
    private String email;
    
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataAdmissao;
    
    private Boolean ativo;
    
    // Constructors
    public FuncionarioDTO() {}
    
    public FuncionarioDTO(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
        this.ativo = true;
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
    }
    
    public String getCargo() {
        return cargo;
    }
    
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
    
    public String getDepartamento() {
        return departamento;
    }
    
    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
    
    public String getMatricula() {
        return matricula;
    }
    
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public LocalDate getDataAdmissao() {
        return dataAdmissao;
    }
    
    public void setDataAdmissao(LocalDate dataAdmissao) {
        this.dataAdmissao = dataAdmissao;
    }
    
    public Boolean getAtivo() {
        return ativo;
    }
    
    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }
    
    @Override
    public String toString() {
        return "FuncionarioDTO{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", cargo='" + cargo + '\'' +
                ", departamento='" + departamento + '\'' +
                ", matricula='" + matricula + '\'' +
                ", email='" + email + '\'' +
                ", dataAdmissao=" + dataAdmissao +
                ", ativo=" + ativo +
                '}';
    }
}
