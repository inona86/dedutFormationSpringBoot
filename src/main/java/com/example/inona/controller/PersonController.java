package com.example.inona.controller;

import com.example.inona.modele.Person;
import com.example.inona.service.ServiceImpl;
import com.example.inona.service.ServicePersonne;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/person")

public class PersonController {

    @Autowired
    private ServicePersonne servicePersonne;

    @PostMapping("/create")
    public void create(@RequestBody Person person){
        servicePersonne.create(person);
    }

    @GetMapping("/readAllPerson")
    public List<Person> readAllPersons(@PathVariable int id){
        servicePersonne.readAllPersons(id);
        return new ArrayList<>();
    }

    @GetMapping("/getPerson")
    public Person getPerson(@PathVariable int id){
        return servicePersonne.getPerson(id);
    }

    @DeleteMapping("/delete")
    public String deletePerson(@PathVariable int id){
        return servicePersonne.deletePerson(id);
    }


    
}
