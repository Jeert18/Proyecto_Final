package com.zegel.gestion.security;

import com.zegel.gestion.dto.AuthResponse;
import com.zegel.gestion.dto.LoginRequest;
import com.zegel.gestion.dto.RegisterRequest;
import com.zegel.gestion.models.Role;
import com.zegel.gestion.models.User;
import com.zegel.gestion.repositories.RoleRepository;
import com.zegel.gestion.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    /**
     * Registro: NO devuelve token.
     * Puede solicitar roles. Si solicita ADMIN:
     * - se concede si el que hace la petición es ADMIN, o
     * - si no hay usuarios en la BD (primer usuario -> bootstrap).
     * En caso contrario, se asigna ROLE_USER por defecto.
     */
    public void register(RegisterRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("El email ya está registrado");
        }

        // Aseguramos que existan roles en BD
        Role roleUser = roleRepository.findByNombre("ROLE_USER")
                .orElseGet(() -> {
                    Role r = new Role();
                    r.setNombre("ROLE_USER");
                    return roleRepository.save(r);
                });

        Role roleAdmin = roleRepository.findByNombre("ROLE_ADMIN")
                .orElseGet(() -> {
                    Role r = new Role();
                    r.setNombre("ROLE_ADMIN");
                    return roleRepository.save(r);
                });

        // Determinar permisos del que llama
        Authentication caller = SecurityContextHolder.getContext().getAuthentication();
        boolean callerIsAdmin = caller != null && caller.isAuthenticated() &&
                caller.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        boolean noUsersExist = userRepository.count() == 0;

        Set<Role> rolesToAssign = new HashSet<>();

        if (request.getRoles() == null || request.getRoles().isEmpty()) {
            rolesToAssign.add(roleUser);
        } else {
            for (String r : request.getRoles()) {
                String norm = r.trim().toUpperCase(Locale.ROOT);
                if (norm.equals("ADMIN") || norm.equals("ROLE_ADMIN")) {
                    if (callerIsAdmin || noUsersExist) {
                        rolesToAssign.add(roleAdmin);
                    } else {
                        // Si el llamador no es admin y ya hay usuarios -> forzamos USER
                        rolesToAssign.add(roleUser);
                    }
                } else {
                    // Cualquier otro valor -> ROLE_USER
                    rolesToAssign.add(roleUser);
                }
            }
        }

        User user = new User();
        user.setNombre(request.getNombre());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRoles(rolesToAssign);

        userRepository.save(user);
    }

    /**
     * Login: autentica y devuelve token.
     */
    public AuthResponse login(LoginRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );

            User user = userRepository.findByEmail(request.getEmail())
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

            String token = jwtService.generateToken(user);
            return AuthResponse.builder().token(token).build();

        } catch (BadCredentialsException ex) {
            throw new RuntimeException("Credenciales inválidas", ex);
        }
    }
}

