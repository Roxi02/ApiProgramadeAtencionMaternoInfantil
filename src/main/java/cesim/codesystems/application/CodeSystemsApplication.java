package cesim.codesystems.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


@SpringBootApplication(scanBasePackages = {"cesim.codesystems.*"})
@EnableJpaRepositories("cesim.codesystems.**")
@EnableJpaAuditing
@EntityScan("cesim.codesystems.**")
public class CodeSystemsApplication {
	public static void main(String[] args) {
		SpringApplication.run(CodeSystemsApplication.class, args);
	}

}
