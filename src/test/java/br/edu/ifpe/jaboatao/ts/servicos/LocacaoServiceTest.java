package br.edu.ifpe.jaboatao.ts.servicos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;

import java.lang.reflect.Method;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import br.edu.ifpe.jaboatao.ts.entidades.Cliente;
import br.edu.ifpe.jaboatao.ts.entidades.Locacao;
import br.edu.ifpe.jaboatao.ts.entidades.Roupa;
import br.edu.ifpe.jaboatao.ts.exceptions.RoupaException;

@TestMethodOrder(MethodOrderer.MethodName.class)
public class LocacaoServiceTest {
	
	LocacaoService service;
	@BeforeEach
	@DisplayName("Metodo de redução")
	public void antesDeCada(){
		service = new LocacaoService();
	}	

	@Test
	@DisplayName("Metodo de Verificação de Teste 01")
	public void Forma1() {

		// Cenario
		//LocacaoService service = new LocacaoService();//Foi tirado para evitar repetição
		Cliente cliente = new Cliente("Ana");
		Roupa roupa = new Roupa("Algodão", "PP", 9, 1.0);
		// acao
		try {
			Locacao locacao = service.alugarRoupa(cliente, roupa);
			fail("Deveria ter ocorrido uma exception.");

			// verificacao

		} catch (RoupaException e) {
			// TODO: handle exception
			assertEquals("Valor Inferior à 10", e.getMessage());
			System.out.println("Valor Inferior à 10, forma1");
		}
	}
	
	//Teste2 - Exception
	@Disabled
	@Test
	@DisplayName("Metodo de Verificação de Teste 02")
	public void Forma2() {
		
		//Cenário
		//LocacaoService service = new LocacaoService();//Foi tirado para evitar repetição
		Cliente cliente = new Cliente("Ruan");
		Roupa roupa = new Roupa("Algodão", "M",24, 7.5);
		
		//Ação
		RoupaException minhaException =assertThrows(RoupaException.class, () -> {
			service.alugarRoupa(cliente,roupa);
			}, "Deveria ter ocorrido uma exception na forma2");
		//Verificação
	assertEquals("Valor Inferior à 10", minhaException.getMessage());
	System.out.println("Valor Inferior à 10, forma2");
		
	}
	
}
