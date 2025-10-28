package com.fincancecar.finance_car_api.model;

import jakarta.persistence.*;

@Entity
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String cpf;
    private Double rendaMensal;

    public Cliente() {}

    public Cliente(String nome, String cpf, Double rendaMensal) {
        this.nome = nome;
        this.cpf = cpf;
        this.rendaMensal = rendaMensal;
    }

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
    public String getCpf() { 
    	return cpf;
    }
    public void setCpf(String cpf) { 
    	this.cpf = cpf; 
    }
    public Double getRendaMensal() {
    	return rendaMensal; 
    }
    public void setRendaMensal(Double rendaMensal) { 
    	this.rendaMensal = rendaMensal; 
    }
}
