package com.wyden.controleestoque.controllers;

import com.wyden.controleestoque.entities.Movement;
import com.wyden.controleestoque.services.MovementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(value = "/movements") // URL principal para movimentações
public class MovementController {

    @Autowired
    private MovementService movementService;

    // 1. GET para listar todas as movimentações
    @GetMapping
    public ResponseEntity<List<Movement>> findAll() {
        List<Movement> list = movementService.findAll();
        return ResponseEntity.ok().body(list);
    }

    // 2. POST para registrar uma nova movimentação (ENTRADA ou SAÍDA)
    @PostMapping
    public ResponseEntity<Movement> register(@RequestBody Movement movement) {
        
        // Chamamos a regra de negócio que salva a movimentação E atualiza o estoque do produto
        Movement newMovement = movementService.registerMovement(movement);

        // Cria a URL (URI) do novo recurso criado (padrão HTTP 201 Created)
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(newMovement.getId()).toUri();
        
        // Retorna o status 201 Created
        return ResponseEntity.created(uri).body(newMovement);
    }
}