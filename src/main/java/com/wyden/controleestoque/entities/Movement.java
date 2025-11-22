package com.wyden.controleestoque.entities;

import jakarta.persistence.*; // Importa todas as anotações do JPA
import java.time.Instant; // Importa a classe para data e hora
import java.util.Objects; // Importa a classe para equals e hashCode

@Entity
@Table(name = "tb_movement")
public class Movement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Instant dataMovimento;
    
    // @Column(columnDefinition = "TEXT")
    private String tipo; // ENTRADA ou SAÍDA

    private Integer quantidade;

    // Relacionamento: Muitas Movimentações (Movement) para Um Produto (Product)
    @ManyToOne
    @JoinColumn(name = "product_id") // Nome da chave estrangeira na tabela tb_movement
    private Product product; 

    // Construtor Padrão (POO - Obrigatório)
    public Movement() {
    }

    // Construtor com argumentos
    public Movement(Long id, Instant dataMovimento, String tipo, Integer quantidade, Product product) {
        this.id = id;
        this.dataMovimento = dataMovimento;
        this.tipo = tipo;
        this.quantidade = quantidade;
        this.product = product;
    }

    // --- Getters e Setters (Omissos por brevidade, mas devem estar no seu código) ---
    // Você deve manter o bloco completo de Getters e Setters aqui!
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getDataMovimento() {
        return dataMovimento;
    }

    public void setDataMovimento(Instant dataMovimento) {
        this.dataMovimento = dataMovimento;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }


    // --- HashCode e Equals ---

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Movement movement = (Movement) o;
        return Objects.equals(id, movement.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}