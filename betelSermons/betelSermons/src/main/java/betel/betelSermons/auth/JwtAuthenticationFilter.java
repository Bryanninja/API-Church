package betel.betelSermons.auth;


import betel.betelSermons.repositories.UserRepository;
import betel.betelSermons.services.TokenService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    TokenService tokenService;

    @Autowired
    UserRepository userRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        var token = this.recoverToken(request);
        if (token != null) {
            // Valida o token e pega o username
            var username = tokenService.validateToken(token);
            // Busca o usuário no banco
            UserDetails user = userRepository.findByUsername(username).orElse(null);

            if (user != null) {
                // Se encontrou o usuário, cria um objeto de autenticação
                var authentication = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
                // E o define no contexto de segurança do Spring, marcando o usuário como logado para esta requisição
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }
        // Continua a cadeia de filtros
        filterChain.doFilter(request, response);
    }

    private String recoverToken(HttpServletRequest request) {
        var authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return null;
        }
        // Remove o "Bearer " para obter apenas o token
        return authHeader.substring(7);
    }
}
