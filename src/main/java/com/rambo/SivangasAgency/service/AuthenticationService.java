package com.rambo.SivangasAgency.service;

import com.rambo.SivangasAgency.model.RegisterResponse;
import com.rambo.SivangasAgency.model.Role;
import com.rambo.SivangasAgency.model.Token;
import com.rambo.SivangasAgency.model.User;
import com.rambo.SivangasAgency.repository.TokenRepository;
import com.rambo.SivangasAgency.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthenticationService {
    private final UserRepository userRepository;
    private final TokenRepository tokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthenticationService(UserRepository userRepository, TokenRepository tokenRepository, PasswordEncoder passwordEncoder, JwtService jwtService, AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.tokenRepository = tokenRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }
    public RegisterResponse register(User request){
        if(userRepository.findByPhone(request.getPhone()).isPresent()){
            return new RegisterResponse("User already Exists","Failed");
        }
        User user=new User();
        user.setName(request.getName());
        user.setPhone(request.getPhone());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.valueOf("EMPLOYEE"));
        String token=jwtService.generateToken(user);
        userRepository.save(user);
        return new RegisterResponse("Registration Successful","Success");
    }
    public RegisterResponse authenticate(User request) throws InterruptedException {
        try{
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getPhone(),
                            request.getPassword()
                    )
            );
        }catch (BadCredentialsException e){
            Thread.sleep(3000);

            return new RegisterResponse("Invalid Login Credentials","false");
        }


        User user = userRepository.findByPhone(request.getPhone()).orElseThrow();
        String jwt = jwtService.generateToken(user);

        revokeAllTokenByUser(user);
        saveUserToken(jwt, user);

        return new RegisterResponse(jwt,"Login Successful",user.getRole().toString().toLowerCase());

    }
    private void revokeAllTokenByUser(User user) {
        List<Token> validTokens = tokenRepository.findAllTokensByUser(user.getId());
        if(validTokens.isEmpty()) {
            return;
        }


        validTokens.forEach(t-> t.setLoggedOut(true));

        tokenRepository.saveAll(validTokens);
    }
    private void saveUserToken(String jwt, User user) {
        Token token = new Token();
        token.setToken(jwt);
        token.setLoggedOut(false);
        token.setUser(user);
        tokenRepository.save(token);
    }
}
