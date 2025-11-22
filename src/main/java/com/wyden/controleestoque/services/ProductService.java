package com.wyden.controleestoque.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wyden.controleestoque.entities.Product;
import com.wyden.controleestoque.repositories.ProductRepository;

@Service
public class ProductService {

    @Autowired // Injeção de Dependência do Repository
    private ProductRepository productRepository;

    // 1. READ ALL (CRUD)
    public List<Product> findAll() {
        return productRepository.findAll();
    }
    
    // 2. CREATE (CRUD)
    public Product insert(Product product) {
        return productRepository.save(product);
    }
    
    // 3. READ BY ID (CRUD)
    public Product findById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found for ID: " + id));
    }
    
    // 4. DELETE (CRUD)
    public void delete(Long id) {
        // findById(id); // Garante que a exceção seja lançada se o ID não existir
        productRepository.deleteById(id);
    }

    // 5. UPDATE (CRUD)
    public Product update(Long id, Product obj) {
        // Busca o produto existente (entity) pelo ID
        Product entity = findById(id);
        
        // Atualiza a entity com os novos dados (obj)
        updateData(entity, obj);
        
        // Salva a entity atualizada (o save faz o update se o ID existir)
        return productRepository.save(entity);
    }

    // Método auxiliar para copiar apenas os dados que vieram na requisição (evita substituir com null)
    private void updateData(Product entity, Product obj) {
        if (obj.getNome() != null) {
            entity.setNome(obj.getNome());
        }
        if (obj.getDescription() != null) {
            entity.setDescription(obj.getDescription());
        }
        if (obj.getPrecoUnitario() != null) {
            entity.setPrecoUnitario(obj.getPrecoUnitario());
        }
        if (obj.getQuantidadeEstoque() != null) {
            entity.setQuantidadeEstoque(obj.getQuantidadeEstoque());
        }
    }
}