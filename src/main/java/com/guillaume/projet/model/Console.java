package com.guillaume.projet.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Entity(name = "console")
@Getter
@Setter
public class Console {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name="name", nullable = false ,unique = true)
    private String name;
    @Column(name="manufacturer", nullable = false)
    private String manufacturer;


    public String toString(){
        return this.name + " - " + this.manufacturer;
    }

}


