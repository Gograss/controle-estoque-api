package com.wyden.controleestoque.entities;

import java.util.Objects;
// As importações JPA já estão corretas na sua imagem
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_product")
public class Product {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(columnDefinition = "TEXT")
	private String nome;
	
	@Column(columnDefinition = "TEXT")
	private String description;
	
	private Double precoUnitario;
	private Integer quantidadeEstoque;

	// CONSTRUTOR PADRÃO (POO - Obrigatório)
	public Product() {
	}

	// CONSTRUTOR COMPLETO
	public Product(Long id, String nome, String description, Double precoUnitario, Integer quantidadeEstoque) {
		this.id = id;
		this.nome = nome;
		this.description = description;
		this.precoUnitario = precoUnitario;
		this.quantidadeEstoque = quantidadeEstoque;
	}

	// GETTERS E SETTERS COMPLETOS
	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }

	public String getNome() { return nome; }
	public void setNome(String nome) { this.nome = nome; }

	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }

	public Double getPrecoUnitario() { return precoUnitario; }
	public void setPrecoUnitario(Double precoUnitario) { this.precoUnitario = precoUnitario; }

	public Integer getQuantidadeEstoque() { return quantidadeEstoque; }
	public void setQuantidadeEstoque(Integer quantidadeEstoque) { this.quantidadeEstoque = quantidadeEstoque; }

	// Métodos essenciais de POO
	@Override
	public String toString() {
		return "Product [id=" + id + ", nome=" + nome + ", estoque=" + quantidadeEstoque + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Product other = (Product) obj;
		return Objects.equals(id, other.id);
	}
}