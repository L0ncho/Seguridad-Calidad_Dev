package com.duoc.veterinaria;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {

    @Autowired
    JWTAuthenticationConfig jwtAuthtenticationConfig;

    @Autowired
    private MyUserDetailsService userDetailsService;

    @PostMapping("/login")
    public String login(
            @RequestParam("user") String username,
            @RequestParam("encryptedPass") String encryptedPass) {

        // 1. Buscamos al usuario en la base de datos
        UserDetails userDetails = userDetailsService.loadUserByUsername(username);

        // 2. Comparamos las contraseñas
        if (!userDetails.getPassword().equals(encryptedPass)) {
            throw new RuntimeException("Credenciales inválidas");
        }

        // 3. Si está todo correcto, sacamos su rol y le fabricamos el token
        String rol = userDetails.getAuthorities().iterator().next().getAuthority().replace("ROLE_", "");
        return jwtAuthtenticationConfig.getJWTToken(username, rol);
    }
}