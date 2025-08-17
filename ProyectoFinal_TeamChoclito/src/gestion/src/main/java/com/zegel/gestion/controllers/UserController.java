package com.zegel.gestion.controllers;

import com.zegel.gestion.models.User;
import com.zegel.gestion.repositories.UserRepository;
import com.zegel.gestion.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;



    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // 🧩 CRUD: Listar todos los usuarios
    @GetMapping
    public List<User> getAll() {
        return userRepository.findAll();
    }

    // 🧩 CRUD: Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<User> getById(@PathVariable Long id) {
        return userRepository.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 🧩 CRUD: Crear
    @PostMapping
    public User create(@RequestBody User user) {
        return userRepository.save(user);
    }

    // 🧩 CRUD: Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<User> update(@PathVariable Long id, @RequestBody User user) {
        return userRepository.findById(id).map(u -> {
            u.setEmail(user.getEmail());
            u.setPassword(user.getPassword());
            u.setRoles(user.getRoles());
            return ResponseEntity.ok(userRepository.save(u));
        }).orElse(ResponseEntity.notFound().build());
    }

    // 🧩 CRUD: Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> delete(@PathVariable Long id) {
        return userRepository.findById(id).map(u -> {
            userRepository.delete(u);
            return ResponseEntity.noContent().build();
        }).orElse(ResponseEntity.notFound().build());
    }
}
