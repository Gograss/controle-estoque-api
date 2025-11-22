package com.wyden.controleestoque.services;

import com.wyden.controleestoque.entities.Movement;
import com.wyden.controleestoque.entities.Product;
import com.wyden.controleestoque.repositories.MovementRepository;
import com.wyden.controleestoque.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // Importante para transações

import java.util.List;

@Service
public class MovementService {

    @Autowired
    private MovementRepository movementRepository;
    
    // Precisamos acessar o estoque do Produto, então injetamos o ProductRepository
    @Autowired
    private ProductRepository productRepository; 

    // O CRUD básico para ler as movimentações
    public List<Movement> findAll() {
        return movementRepository.findAll();
    }
    
    // --------------------------------------------------------------------------------
    // REGRA DE NEGÓCIO PRINCIPAL: Salvar a Movimentação e Atualizar o Estoque
    // --------------------------------------------------------------------------------
    
    @Transactional // <--- Garante que tudo seja feito ou nada seja feito (Atomicidade)
    public Movement registerMovement(Movement movement) {
        
        // 1. Busca o Produto relacionado à Movimentação (Para ter o ID e o estoque atual)
        Product product = productRepository.findById(movement.getProduct().getId())
                .orElseThrow(() -> new RuntimeException("Product not found for ID: " + movement.getProduct().getId()));

        // 2. Calcula o Novo Estoque
        Integer newStock = product.getQuantidadeEstoque();
        
        // Se for ENTRADA, soma. Se for SAÍDA, subtrai.
        if ("ENTRADA".equalsIgnoreCase(movement.getTipo())) {
            newStock += movement.getQuantidade();
        } else if ("SAIDA".equalsIgnoreCase(movement.getTipo())) {
            if (newStock < movement.getQuantidade()) {
                throw new RuntimeException("Insufficient stock for product ID: " + product.getId());
            }
            newStock -= movement.getQuantidade();
        } else {
            throw new RuntimeException("Invalid movement type: " + movement.getTipo());
        }

        // 3. Atualiza o Produto na memória
        product.setQuantidadeEstoque(newStock);
        
        // 4. Salva o Produto (UPDATE) e a Movimentação (CREATE)
        productRepository.save(product);
        
        return movementRepository.save(movement);
    }
    
    // Método para buscar movimentação por ID (Se necessário)
    public Movement findById(Long id) {
        return movementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movement not found for ID: " + id));
    }
}