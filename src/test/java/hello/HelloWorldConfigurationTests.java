package hello;

import net.objecthunter.exp4j.ExpressionBuilder; // Додай цей імпорт
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
public class HelloWorldConfigurationTests {

	@LocalServerPort
	private int port;

	@Autowired
	private TestRestTemplate restTemplate;

	@Test
	void testCalculatorLogic() {
		// Перевіряємо математичну логіку бібліотеки
		double result = new ExpressionBuilder("2+2*5").build().evaluate();
		assertEquals(12.0, result);
	}

	@Test
	void testFailureExample() {
		double result = new ExpressionBuilder("10-2").build().evaluate();
		assertEquals(8.0, result);
	}
}