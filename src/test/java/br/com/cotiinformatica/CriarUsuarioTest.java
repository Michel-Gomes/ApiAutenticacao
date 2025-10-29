package br.com.cotiinformatica;

import static org.assertj.core.api.Assertions.fail;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import java.util.Locale;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.javafaker.Faker;

import br.com.cotiinformatica.dtos.CriarUsuarioRequestDto;

@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CriarUsuarioTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	// Atributo para armazenar o email do
	// usuário cadastrado no primeiro teste
	public static String emailUsuario;

	@Test
	@DisplayName("Deve criar um usuário com sucesso.")
	@Order(1)
	public void criarUsuarioComSucesso() {
		try {

			var faker = new Faker(Locale.of("pt-BR"));

			var request = new CriarUsuarioRequestDto();
			request.setNome(faker.name().firstName() + " " + faker.name().lastName());
			request.setEmail(faker.internet().emailAddress());
			request.setSenha("@Teste2025");

			var result = mockMvc.perform(post("/api/v1/usuarios/criar").contentType("application/json")
					.content(objectMapper.writeValueAsString(request))).andReturn();

			// Assert (Verificar o resultado obtido)
			assertEquals(200, result.getResponse().getStatus());

			emailUsuario = request.getEmail();

		} catch (Exception e) {
			fail("Teste falhou: " + e.getMessage());
		}
	}

	@Test
	@DisplayName("Deve validar todos os campos como obrigatórios.")
	@Order(2)
	public void validarCamposObrigatorios() {
		try {

			// Arrange(Criar os dados da requisição do teste)

			var request = new CriarUsuarioRequestDto();
			request.setNome(null);
			request.setEmail(null);
			request.setSenha(null);

			var result = mockMvc.perform(post("/api/v1/usuarios/criar").contentType("application/json")
					.content(objectMapper.writeValueAsString(request))).andReturn();

			assertEquals(400, result.getResponse().getStatus());

			assertTrue(result.getResponse().getContentAsString().contains("O nome do usuário é obrigatório."));

			assertTrue(result.getResponse().getContentAsString().contains("O email do usuário é obrigatório."));

			assertTrue(result.getResponse().getContentAsString().contains("A senha do usuário é obrigatório."));
		} catch (Exception e) {
			fail("Teste falhou: " + e.getMessage());
		}
	}

	@Test
	@DisplayName("Deve validar senha forte.")
	@Order(3)
	public void validarSenhaForte() {
		try {
			
			var faker = new Faker(Locale.of("pt-BR"));

			var request = new CriarUsuarioRequestDto();
			request.setNome(faker.name().firstName() + " " + faker.name().lastName());
			request.setEmail(faker.internet().emailAddress());
			request.setSenha("cotiinformatica"); // Senha fraca

			var result = mockMvc.perform(
					post("/api/v1/usuarios/criar")
					.contentType("application/json")
					.content(objectMapper.writeValueAsString(request))
					).andReturn();

			assertEquals(400, result.getResponse().getStatus());

			assertTrue(result.getResponse().getContentAsString().contains("A senha deve ter no mínimo 8 caracteres, incluindo pelo menos uma letra maiúscula, uma letra minúscula, um número e um caractere especial."));
		}
		catch (Exception e) {
			fail("Teste falhou: " + e.getMessage());
		}
	}

	@Test
	@DisplayName("Não deve permitir o cadastro de emails iguais para o usuário.")
	@Order(4)
	public void verificarEmailJaCadastrado() {
		try {
			
			var faker = new Faker(Locale.of("pt-BR"));
			
			var request = new CriarUsuarioRequestDto();
			request.setNome(faker.name().firstName() + " " + faker.name().lastName());
			request.setEmail(emailUsuario); // Email já cadastrado no teste 1
			request.setSenha("@Teste2025");
			
			var result = mockMvc.perform(
					post("/api/v1/usuarios/criar")
					.contentType("application/json")
					.content(objectMapper.writeValueAsString(request))
					).andReturn();
			assertEquals(409, result.getResponse().getStatus());
			
			assertTrue(result.getResponse().getContentAsString().contains("O email informado já está cadastrado. Tente outro."));
		}
		catch (Exception e) {
			fail("Teste falhou: " + e.getMessage());
		}
	}

}
