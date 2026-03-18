package com.duoc.veterinaria;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. Buscamos el usuario en nuestra Base de Datos usando el repositorio
        User user = userRepository.findByUsername(username);
        
        // 2. Si no existe, lanzamos un error
        if (user == null) {
            throw new UsernameNotFoundException("Usuario no encontrado en la base de datos: " + username);
        }
        
        // 3. Si existe, lo transformamos en un usuario que el guardia de Spring Security entienda
        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword()) 
                .roles(user.getRol())
                .build();
    }
}