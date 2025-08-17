package com.zegel.gestion.services;

import com.zegel.gestion.models.Tarea;
import com.zegel.gestion.repositories.TareaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TareaService {

    @Autowired
    private TareaRepository tareaRepository;


}
