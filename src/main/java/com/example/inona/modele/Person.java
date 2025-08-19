package com.example.inona.modele;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Person {
    private String nom;
    private String prenom;
    private String description;
    private int age;
    private int id;

    @Override
    public String toString(){
        return "Person{"+"nom"+nom+"prenom"+prenom+"age"+age+"description"+description;
    }


}
