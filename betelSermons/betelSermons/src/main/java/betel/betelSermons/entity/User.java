package betel.betelSermons.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "users")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User implements UserDetails { // <-- IMPLEMENTE UserDetails AQUI

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String password;
    private String role;

    // MÉTODOS OBRIGATÓRIOS DO UserDetails

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Define o papel/autoridade do usuário.
        // Se a role for "ROLE_ADMIN", a autoridade será "ROLE_ADMIN".
        return List.of(new SimpleGrantedAuthority(this.role));
    }

    // O getPassword() e getUsername() já são gerados pelo Lombok (@Data)

    @Override
    public boolean isAccountNonExpired() {
        return true; // A conta não expira
    }

    @Override
    public boolean isAccountNonLocked() {
        return true; // A conta não está bloqueada
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true; // As credenciais não expiram
    }

    @Override
    public boolean isEnabled() {
        return true; // A conta está ativa
    }
}