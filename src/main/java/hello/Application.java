package hello;

import net.objecthunter.exp4j.ExpressionBuilder;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class Application {

	@RequestMapping("/")
	public String home() {
		return "Hello Docker World! Для калькулятора перейдіть на /calculate?exp=2+2";
	}

	@RequestMapping("/calculate")
	public String calculate(@RequestParam(value = "exp", required = false) String exp) {
		if (exp == null || exp.isEmpty()) {
			return "Введіть вираз, наприклад: /calculate?exp=5*5";
		}
		try {
			double result = new ExpressionBuilder(exp).build().evaluate();
			return "Результат [" + exp + "] = " + result;
		} catch (Exception e) {
			return "Помилка у виразі!";
		}
	}

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

}