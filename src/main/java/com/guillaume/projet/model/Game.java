package com.guillaume.projet.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity(name = "game")
@Getter
@Setter
public class Game {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name="title", nullable = false )
    private String title;
    @Column(name="type", nullable = false)
    private String type;
    @Column(name="publish_at", nullable = false)
    private Date publishAt;
    @ManyToOne
    @JoinColumn(name = "id_console", nullable = false)
    private Console console;


    public String toString(){
        return this.title
                + " , " +
                this.type
                + " , " +
                this.publishAt
                + " , " +
                this.console;
    }

}
