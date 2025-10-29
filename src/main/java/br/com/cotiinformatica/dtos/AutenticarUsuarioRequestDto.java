package br.com.cotiinformatica.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class AutenticarUsuarioRequestDto {

	@Email(message = "O email de acesso deve ser um endereço de email de acesso é obrigatório.")
	
	@NotEmpty(message = "O email do usuário é obrigatório.")
	private String email;
	
	
	@Size(min = 8, message = "A senha de acesso deve conter no mínimo 8 caracteres.")
	
	@NotEmpty(message = "A senha do usuário é obrigatório.")
	private String senha;

}