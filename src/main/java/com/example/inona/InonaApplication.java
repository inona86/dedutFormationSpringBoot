package com.example.inona;

import com.example.inona.modele.Person;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class InonaApplication {

	public static void main(String[] args) {

       SpringApplication.run(InonaApplication.class, args);

        /*
        var context =SpringApplication.run(InonaApplication.class, args);

        Person person = context.getBean(Person.class);
        System.out.println(person.toString());

/*
		var context = SpringApplication.run(InonaApplication.class, args);
		PizzaControleur pizzaControleur = context.getBean(PizzaControleur.class);
		System.out.println(pizzaControleur.getPizza());
 */


	}

}
