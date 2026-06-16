package cat.itacademy.s04.t02.n01.fruit_api_h2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {
		"cat.itacademy.s04.t02",
		"cat.itacademy.s04.t02.n01.fruit_api_h2",
		"cat.itacademy.s04.t02.n02.fruit"
})
@EnableJpaRepositories(basePackages = {
		"cat.itacademy.s04.t02.n01.fruit_api_h2.repositories",
		"cat.itacademy.s04.t02.n02.fruit.repositories"
})
@EntityScan(basePackages = {
		"cat.itacademy.s04.t02.n01.fruit_api_h2.models",
		"cat.itacademy.s04.t02.n02.fruit.models"
})
public class FruitApiH2Application {

	public static void main(String[] args) {
		SpringApplication.run(FruitApiH2Application.class, args);
	}

}
