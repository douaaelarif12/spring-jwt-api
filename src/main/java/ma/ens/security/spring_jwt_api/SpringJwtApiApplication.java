package ma.ens.security.spring_jwt_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "ma.ens.security")
@EnableJpaRepositories(basePackages = "ma.ens.security.repositories")
@EntityScan(basePackages = "ma.ens.security.entities")
public class SpringJwtApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringJwtApiApplication.class, args);
    }
}