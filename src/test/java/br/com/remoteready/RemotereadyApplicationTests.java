package br.com.remoteready;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test") // Garante que o contexto suba usando o H2 e configs de teste
class RemotereadyApplicationTests {

	@Test
	void contextLoads() {
		// Este teste apenas verifica se o contexto do Spring (Beans, configs) sobe sem erros
	}

}
