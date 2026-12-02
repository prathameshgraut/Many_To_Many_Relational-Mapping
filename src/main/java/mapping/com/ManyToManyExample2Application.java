package mapping.com;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ManyToManyExample2Application {

	public static void main(String[] args) {
		SpringApplication.run(ManyToManyExample2Application.class, args);
	}

}
