package com.zegel.gestion.controllers;

import com.zegel.gestion.models.Role;
import com.zegel.gestion.repositories.RoleRepository;
import com.zegel.gestion.services.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    @Autowired
    private RoleService roleService;

    private final RoleRepository roleRepository;

    public RoleController(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }



    // 🧩 CRUD: Obtener todos los roles
    @GetMapping
    public List<Role> getAll() {
        return roleRepository.findAll();
    }

    // 🧩 CRUD: Obtener un rol por ID
    @GetMapping("/{id}")
    public ResponseEntity<Role> getById(@PathVariable Long id) {
        return roleRepository.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 🧩 CRUD: Crear nuevo rol
    @PostMapping
    public Role create(@RequestBody Role role) {
        return roleRepository.save(role);
    }

    // 🧩 CRUD: Actualizar un rol
    @PutMapping("/{id}")
    public ResponseEntity<Role> update(@PathVariable Long id, @RequestBody Role role) {
        return roleRepository.findById(id).map(r -> {
            r.setNombre(role.getNombre());
            return ResponseEntity.ok(roleRepository.save(r));
        }).orElse(ResponseEntity.notFound().build());
    }

    // 🧩 CRUD: Eliminar un rol
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> delete(@PathVariable Long id) {
        return roleRepository.findById(id).map(r -> {
            roleRepository.delete(r);
            return ResponseEntity.noContent().build();
        }).orElse(ResponseEntity.notFound().build());
    }
}
