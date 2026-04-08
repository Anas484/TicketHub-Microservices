package com.ticket.user.security;


import com.ticket.user.dto.LoginRequestDTO;
import com.ticket.user.dto.LoginResponseDTO;
import com.ticket.user.dto.SignupRequestDTO;
import com.ticket.user.dto.SignupResponseDTO;
import com.ticket.user.models.Customer;
//import com.ticket.user.models.JwtToken;
import com.ticket.user.repository.CustomerRepo;
//import com.ticket.user.repository.JwtRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final CustomerRepo customerRepo;
//    private final JwtRepo jwtRepo;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public LoginResponseDTO login(LoginRequestDTO request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password())
        );
        Customer customer = (Customer) authentication.getPrincipal();
        String token = authUtil.generateToken(customer);
//        JwtToken jwtToken = new JwtToken();
//        jwtToken.setToken(token);
//        jwtToken.setCustomer(customer);
//        jwtRepo.save(jwtToken);
        log.info("Logged In User: {}", customer.getUsername());
        return new LoginResponseDTO(
                customer.getId(),
                token
        );

    }

    public SignupResponseDTO signup(SignupRequestDTO request) {
        Customer customer = customerRepo.findByUsername(request.username()).orElse(null);
        if (customer != null) {
            throw new RuntimeException("Username already exists");
        }
        Customer newCustomer = new Customer();
        if (request.password() != null || request.username() != null) {
            newCustomer.setUsername(request.username());
            newCustomer.setPassword(passwordEncoder.encode(request.password()));
            newCustomer.setRoles(request.roles());
            customerRepo.save(newCustomer);
            log.info("New Customer Created: {}", newCustomer.getUsername());
            return new SignupResponseDTO(
                    newCustomer.getId(),
                    newCustomer.getUsername(),
                    newCustomer.getRoles()
            );
        }
        return new SignupResponseDTO(
                newCustomer.getId(),
                newCustomer.getUsername(), newCustomer.getRoles());
    }
}

