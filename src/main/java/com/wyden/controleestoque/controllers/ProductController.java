package com.wyden.controleestoque.controllers;

import java.net.URI; // <--- NOVO
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping; // <--- NOVO
import org.springframework.web.bind.annotation.RequestBody; // <--- NOVO
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder; // <--- NOVO
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping; // <--- NOVA IMPORTAÇÃO
import org.springframework.web.bind.annotation.PutMapping;


import com.wyden.controleestoque.entities.Product;
import com.wyden.controleestoque.services.ProductService;

@RestController
@RequestMapping(value = "/products") // URL principal para a API
public class ProductController {

    @Autowired // Injeta o Service que acabamos de completar
    private ProductService productService;

    @GetMapping // Mapeia a requisição GET para /products
    public ResponseEntity<List<Product>> findAll() {
        List<Product> list = productService.findAll();
        // Retorna 200 OK com o corpo da lista de produtos (convertida para JSON)
        return ResponseEntity.ok().body(list);
    }
    
 // Dentro da classe ProductController

    @PostMapping  //incluido para adicionar novo endpoint
    public ResponseEntity<Product> insert(@RequestBody Product product) {
        // 1. Chama o Service para salvar o produto no banco de dados.
        Product newProduct = productService.insert(product);
        
        // 2. Cria a URL (URI) do novo recurso criado (padrão HTTP 201 Created).
        // Exemplo: http://localhost:8081/products/1
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(newProduct.getId()).toUri();
        
        // 3. Retorna o status 201 Created junto com o novo produto inserido.
        return ResponseEntity.created(uri).body(newProduct);
    }
    
 // Dentro da classe ProductController

    @GetMapping(value = "/{id}") // Mapeia a requisição GET para /products/5
    public ResponseEntity<Product> findById(@PathVariable Long id) {
        Product obj = productService.findById(id);
        return ResponseEntity.ok().body(obj);
    } 
 // Mapeia a requisição DELETE para /products/5
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productService.delete(id);
        // Retorna o status 204 No Content (padrão para exclusão bem-sucedida)
        return ResponseEntity.noContent().build();
    } 
    
 // Mapeia a requisição PUT para /products/5
    @PutMapping(value = "/{id}")
    public ResponseEntity<Product> update(@PathVariable Long id, @RequestBody Product obj) {
        Product newObj = productService.update(id, obj);
        // Retorna o status 200 OK com o objeto atualizado no corpo
        return ResponseEntity.ok().body(newObj);
    }
}