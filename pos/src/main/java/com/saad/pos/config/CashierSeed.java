
package com.saad.pos.config;

import com.saad.pos.Entity.UserEntity;
import com.saad.pos.Repository.UserRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@Profile("local")
public class CashierSeed {
    @Bean
    public CommandLineRunner seedCashier(UserRepo repo, PasswordEncoder encoder) {
        return args -> {
            String password = System.getenv("POS_TEST_PASSWORD");
            if (password == null || password.isBlank()) return;
            if (repo.findByUsername("cashier").isPresent()) return;

            UserEntity account = new UserEntity();
            account.setUsername("cashier");
            account.setPasswordHash(encoder.encode(password));
            repo.save(account);
        };
    }
}





