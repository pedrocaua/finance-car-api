package com.fincancecar.finance_car_api.model;

import jakarta.persistence.*;

@Entity
public class Veiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String modelo;
    private Double preco;
    private Integer ano;

    public Veiculo() {}

    public Veiculo(String modelo, Double preco, Integer ano) {
        this.modelo = modelo;
        this.preco = preco;
        this.ano = ano;
    }

    public Long getId() { 
    	return id; 
    }
    public void setId(Long id) { 
    	this.id = id; 
    }
    public String getModelo() { 
    	return modelo; 
    }
    public void setModelo(String modelo) { 
    	this.modelo = modelo; 
    }
    public Double getPreco() { 
    	return preco; 
    }
    public void setPreco(Double preco) { 
    	this.preco = preco; 
    }
    public Integer getAno() { 
    	return ano; 
    }
    public void setAno(Integer ano) { 
    	this.ano = ano; 
    }
}
