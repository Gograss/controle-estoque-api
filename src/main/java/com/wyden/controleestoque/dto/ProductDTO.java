package com.wyden.controleestoque.dto;

import org.springframework.beans.BeanUtils;

// Importa a nova Entity do seu projeto de estoque!
import com.wyden.controleestoque.entities.Product;

public class ProductDTO {
	
	// Atributos - Iguais à Entity, mas sem anotações JPA
	private Long id;
	private String nome;
	private String description;
	private Double precoUnitario;
	private Integer quantidadeEstoque;

	// 1. CONSTRUTOR PADRÃO (POO)
	public ProductDTO() {
	}

	// 2. CONSTRUTOR COMPLETO
	public ProductDTO(Long id, String nome, String description, Double precoUnitario, Integer quantidadeEstoque) {
		this.id = id;
		this.nome = nome;
		this.description = description;
		this.precoUnitario = precoUnitario;
		this.quantidadeEstoque = quantidadeEstoque;
	}

	// 3. CONSTRUTOR DE CÓPIA (Para conversão Entity -> DTO)
	// Usa BeanUtils para copiar as propriedades
	public ProductDTO(Product entity) {
		BeanUtils.copyProperties(entity, this);
	}
	
	// GETTERS E SETTERS (POO - Encapsulamento)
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

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Double getPrecoUnitario() {
		return precoUnitario;
	}

	public void setPrecoUnitario(Double precoUnitario) {
		this.precoUnitario = precoUnitario;
	}
	
	public Integer getQuantidadeEstoque() {
		return quantidadeEstoque;
	}

	public void setQuantidadeEstoque(Integer quantidadeEstoque) {
		this.quantidadeEstoque = quantidadeEstoque;
	}
}