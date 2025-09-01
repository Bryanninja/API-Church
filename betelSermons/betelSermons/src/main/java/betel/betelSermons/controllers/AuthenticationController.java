package betel.betelSermons.controllers;

import betel.betelSermons.Login.LoginRequestDTO;
import betel.betelSermons.Login.LoginResponseDTO;
import betel.betelSermons.entity.User;
import betel.betelSermons.services.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthenticationController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;


    @PostMapping("/login")
    public ResponseEntity login(@RequestBody @Valid LoginRequestDTO data){
        // 1. Cria um objeto de autenticação com os dados recebidos
        var usernamePassword = new UsernamePasswordAuthenticationToken(data.username(), data.password());
        // 2. O AuthenticationManager vai chamar nosso AuthenticationService para validar o usuário e senha
        var auth = this.authenticationManager.authenticate(usernamePassword);

        // 3. Se a autenticação foi bem-sucedida, gera o token
        var user = (User) auth.getPrincipal();
        var token = tokenService.generateToken(user);

        //retorna o token em um DTO
        return  ResponseEntity.ok(new LoginResponseDTO(token));
    }
}
