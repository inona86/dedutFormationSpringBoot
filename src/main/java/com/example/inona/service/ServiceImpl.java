package com.example.inona.service;

import com.example.inona.modele.Person;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

public class ServiceImpl implements  ServicePersonne{

    private List<Person> persons = new ArrayList<>();
    @Override
    public Person create(Person person) {
        persons.add(person);
        return person;
    }

    @Override
    public List<Person> readAllPersons(int id) {
        return  new ArrayList<>();
    }

    @Override
    public Person getPerson(int id) {
        if (id >= 0 && id < persons.size()){
            return persons.get(id);
        }
        return null;
    }

    @Override
    public String deletePerson( int id) {
        if (id >= 0 && id < persons.size()) {
            persons.remove(id);
            return "personne supprimé avec succes";
        }
        return "Personne non troiuver";
    }
}
