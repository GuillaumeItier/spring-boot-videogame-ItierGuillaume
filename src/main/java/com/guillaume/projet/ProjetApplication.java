package com.guillaume.projet;

import com.guillaume.projet.model.Game;
import com.guillaume.projet.repository.GameRepository;
import com.guillaume.projet.model.Console;
import com.guillaume.projet.repository.ConsoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.sql.Date;


@SpringBootApplication
public class ProjetApplication implements CommandLineRunner {

    @Autowired
    private ConsoleRepository consoleRepository;
    @Autowired
    private GameRepository gameRepository;
	public static void main(String[] args) {
		SpringApplication.run(ProjetApplication.class, args);
	}


    @Override
    public void run(String... args) throws Exception {
        Console console = new Console();
        console.setName("N64");
        console.setManufacturer("Nintendo");
        consoleRepository.save(console);
        for (Console consoles : consoleRepository.findAll()){
            System.out.println(consoles);
        }
        System.out.println(consoleRepository.findById(5));

        Console ps5 = consoleRepository.findById(1).get();

        Game game = new Game();
        game.setTitle("Dark Soul");
        game.setType("dark-fantasy");
        game.setPublishAt(Date.valueOf("2011-09-22"));
        game.setConsole(ps5);
        gameRepository.save(game);

        Console N64 = consoleRepository.findById(5).get();

        Game oot = new Game();
        oot.setTitle("Legend of Zelda - Ocarina of Time");
        oot.setType("aventure");
        oot.setPublishAt(Date.valueOf("1998-11-21"));
        oot.setConsole(N64);
        gameRepository.save(oot);

        System.out.println(gameRepository.findById(2));
        for (Game games : gameRepository.findAll()){
            System.out.println(games);
        }

    }
}
