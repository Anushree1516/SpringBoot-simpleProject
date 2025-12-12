package com.Controller;

import com.Servicer.HomeService;
import com.Model.Model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
public class HomeController {

    @Autowired
    HomeService service;

    @GetMapping("/get")
    public List<Model> getModel(){
        return service.getModel();
    }
    @PostMapping("/post")

    public Model addModel(@RequestBody Model model){
        return service.addMode(model);
    }
@GetMapping("/get/{id}")
    public Model getProductById(@PathVariable int id){
        return service.getModelById(id);
}

}
