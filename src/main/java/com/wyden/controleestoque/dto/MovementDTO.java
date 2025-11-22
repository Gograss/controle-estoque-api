package com.wyden.controleestoque.dto;

import java.time.Instant;

import org.springframework.beans.BeanUtils;

import com.wyden.controleestoque.entities.Movement;
import com.wyden.controleestoque.entities.Product; 
// Precisamos dessa importação, pois o construtor fará a conversão da Entity

public class MovementDTO {

	private Long id;
	private Instant dataMovimento; // A data do evento
	private String tipo;           // "ENTRADA" ou "SAIDA"
	private Integer quantidade;    // A quantidade de itens movimentados
	
    // Chave estrangeira: Representa o ID do produto movimentado
	private Long productId; 

	// 1. CONSTRUTOR PADRÃO (POO)
	public MovementDTO() {
	}

	// 2. CONSTRUTOR DE CÓPIA (Para conversão Entity -> DTO)
    // Este construtor é vital para converter a Entity lida do banco em um DTO
	public MovementDTO(Movement entity) {
        // Copia campos com nomes idênticos (id, tipo, quantidade, dataMovimento)
		BeanUtils.copyProperties(entity, this);
        
        // Adiciona a referência ao ID do Produto
        if (entity.getProduct() != null) {
            this.productId = entity.getProduct().getId();
        }
	}
    
    // 3. CONSTRUTOR COMPLETO
	public MovementDTO(Long id, Instant dataMovimento, String tipo, Integer quantidade, Long productId) {
		this.id = id;
		this.dataMovimento = dataMovimento;
		this.tipo = tipo;
		this.quantidade = quantidade;
		this.productId = productId;
	}

    // GETTERS E SETTERS (POO - Encapsulamento)

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }

	public Instant getDataMovimento() { return dataMovimento; }
	public void setDataMovimento(Instant dataMovimento) { this.dataMovimento = dataMovimento; }

	public String getTipo() { return tipo; }
	public void setTipo(String tipo) { this.tipo = tipo; }

	public Integer getQuantidade() { return quantidade; }
	public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }

	public Long getProductId() { return productId; }
	public void setProductId(Long productId) { this.productId = productId; }
}





