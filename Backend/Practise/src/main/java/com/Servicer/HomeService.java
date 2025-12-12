package com.Servicer;

import com.Repository.ModelRepository;
import com.Model.Model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class HomeService {

    @Autowired
    ModelRepository repo;

    public List<Model> getModel(){
        return repo.findAll();
    }
    public Model addMode(Model model){

       return repo.save(model);

    }
    public Model getModelById(int id) {
        return repo.findById(id).orElse(null);
    }

    }

