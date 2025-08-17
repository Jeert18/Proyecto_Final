package com.zegel.gestion.services;

import com.zegel.gestion.models.User;
import com.zegel.gestion.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;


}
