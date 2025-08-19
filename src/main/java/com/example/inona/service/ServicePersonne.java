package com.example.inona.service;

import com.example.inona.modele.Person;
import org.apache.catalina.LifecycleState;

import java.util.List;

public interface ServicePersonne {
    Person create(Person person);
    List<Person> readAllPersons(int id);
    Person getPerson(int id);
    String deletePerson(int id);

}
