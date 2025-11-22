package com.wyden.controleestoque.repositories;

import com.wyden.controleestoque.entities.Movement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Embora JpaRepository já contenha essa anotação, é uma boa prática adicionar
public interface MovementRepository extends JpaRepository<Movement, Long> {
    
    // Nenhuma implementação é necessária aqui!
    // JpaRepository já fornece: save, findById, findAll, delete, etc.
}