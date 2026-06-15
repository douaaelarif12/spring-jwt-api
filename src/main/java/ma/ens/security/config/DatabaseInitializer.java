package ma.ens.security.config;

import ma.ens.security.entities.Role;
import ma.ens.security.entities.User;
import ma.ens.security.repositories.RoleRepository;
import ma.ens.security.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class DatabaseInitializer {

    @Bean
    CommandLineRunner init(RoleRepository roleRepo,
                           UserRepository userRepo,
                           BCryptPasswordEncoder encoder) {
        return args -> {
            if (userRepo.count() == 0) {
                Role adminRole = roleRepo.save(new Role(null, "ROLE_ADMIN"));
                Role userRole  = roleRepo.save(new Role(null, "ROLE_USER"));

                userRepo.saveAll(List.of(
                    new User(null, "admin", encoder.encode("1234"),
                             true, List.of(adminRole, userRole)),
                    new User(null, "user",  encoder.encode("1111"),
                             true, List.of(userRole))
                ));
                System.out.println("✅ Données JWT initialisées !");
            }
        };
    }
}