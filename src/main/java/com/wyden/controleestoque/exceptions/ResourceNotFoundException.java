package com.wyden.controleestoque.exceptions;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// Esta anotação diz ao Spring: use o status HTTP 404 (Not Found)
@ResponseStatus(HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	// O construtor recebe a mensagem de erro (ex: "Produto não encontrado")
	public ResourceNotFoundException(String msg) {
		super(msg);
	}
}
