package br.com.cotiinformatica.helpers;

import java.util.Date;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

public class JwtHelper {

	/* Método para que possamos gerar um TOKEN JWT
	 *  com as credenciais do usuário autenticado
	 */
	
	public String generateToken(String user, long expiration, String secretkey) {
		
		//Data atual (momento da geração do token)
		Date dataAtual = new Date();
		
		//Data de expiração do token (Atual + tempo em milissegundos)
		Date dataExpiracao = new Date(dataAtual.getTime() + expiration);
		
		return Jwts.builder()
				.setSubject(user) // definindo o usuário (email)
				.setIssuedAt(dataAtual) // definindo a data de criação do token
				.setExpiration(dataExpiracao) // definindo a data de expiração do token
				.signWith(SignatureAlgorithm.HS256, secretkey) // definindo o algoritmo de criptografia e a chave
																// secreta
				.compact(); // gerando o token
	}
}
