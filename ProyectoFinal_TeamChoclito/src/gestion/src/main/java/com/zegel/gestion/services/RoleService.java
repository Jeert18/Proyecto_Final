package com.zegel.gestion.services;

import com.zegel.gestion.models.Role;
import com.zegel.gestion.repositories.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleService {

    @Autowired
    private RoleRepository roleRepository;


}
