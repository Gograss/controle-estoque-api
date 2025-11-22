package com.wyden.controleestoque.dto;

public class ProductSalesDTO {

    // Informações básicas do produto
    private Long productId;
    private String productName;
    
    // Dados consolidados do relatório
    private Long totalSalesQuantity; // Quantidade total vendida/saída
    private Double totalSalesValue;  // Valor total das vendas (Preço * Quantidade)

    // Construtor completo (POO)
    public ProductSalesDTO(Long productId, String productName, Long totalSalesQuantity, Double totalSalesValue) {
        this.productId = productId;
        this.productName = productName;
        this.totalSalesQuantity = totalSalesQuantity;
        this.totalSalesValue = totalSalesValue;
    }

    // Construtor padrão (POO)
    public ProductSalesDTO() {
    }

    // GETTERS E SETTERS (POO - Encapsulamento)
    // ... (Inclua todos os getters e setters para productId, productName, totalSalesQuantity, totalSalesValue)
    
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public Long getTotalSalesQuantity() { return totalSalesQuantity; }
    public void setTotalSalesQuantity(Long totalSalesQuantity) { this.totalSalesQuantity = totalSalesQuantity; }

    public Double getTotalSalesValue() { return totalSalesValue; }
    public void setTotalSalesValue(Double totalSalesValue) { this.totalSalesValue = totalSalesValue; }
}