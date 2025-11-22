package com.wyden.controleestoque.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository; // <--- NOVA IMPORTAÇÃO CRUCIAL!

import com.wyden.controleestoque.entities.Product;

@Repository // <--- ANOTAÇÃO QUE FALTAVA!
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    // Nenhuma implementação é necessária aqui!
}

