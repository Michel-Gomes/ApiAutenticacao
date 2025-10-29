package br.com.cotiinformatica.handlers;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ValidationExceptionHandler {

	// Classe para tratar exceções de validação Obs: Capturar erros de validação de DTOs com @Valid
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Object> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
		
		Map<String, Object> body = new HashMap<>();
		body.put("timestamp", LocalDateTime.now());
		body.put("status", HttpStatus.BAD_REQUEST.value());
		
		//Lista de erros: campo e mensagem
		
		Map<String, String> errors = ex.getBindingResult()
				.getFieldErrors()
				.stream()
				.collect(Collectors.toMap(
                       FieldError::getField,
                       FieldError::getDefaultMessage,
                       (msg1, msg2) -> msg1 // Caso haja mensagens duplicadas para o mesmo campo)
                        ));
		body.put("errors", errors);
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
	}
	
}
