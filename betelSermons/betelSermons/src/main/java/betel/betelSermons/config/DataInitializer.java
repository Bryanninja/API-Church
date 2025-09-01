package betel.betelSermons.config;

import betel.betelSermons.entity.User;
import betel.betelSermons.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;


@Component
public class DataInitializer implements CommandLineRunner {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    @Override
    public void run(String... args) throws Exception {
        // Verifica se já existe um usuário admin para não criar duplicado
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            // IMPORTANTE: Criptografe a senha!
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole("ROLE_ADMIN"); // O Spring Security espera o prefixo "ROLE_"
            userRepository.save(admin);
            System.out.println("✅✅✅✅✅ Usuário admin padrão criado!");
        }else{
            System.out.println("🔍Já criado usuario");
        }
    }
}
