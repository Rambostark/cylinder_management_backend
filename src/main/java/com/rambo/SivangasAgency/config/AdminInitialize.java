package com.rambo.SivangasAgency.config;

import com.rambo.SivangasAgency.model.Role;
import com.rambo.SivangasAgency.model.User;
import com.rambo.SivangasAgency.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminInitialize implements ApplicationRunner {
    @Value("${admin.name}")
    String  name;
    @Value("${admin.phone}")
    String phone;
    @Value("${admin.password}")
    String password;
    @Value("${admin.role}")
    String role;
    @Autowired
    private final UserRepository userRepository;
    @Autowired
    private final PasswordEncoder passwordEncoder;

    public AdminInitialize(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        if(userRepository.findByPhone(phone).isEmpty()){
            User user=new User();
            user.setRole(Role.valueOf(role));
            user.setName(name);
            user.setPhone(phone);
            user.setPassword(passwordEncoder.encode(password));
            userRepository.save(user);
        }

    }
}
