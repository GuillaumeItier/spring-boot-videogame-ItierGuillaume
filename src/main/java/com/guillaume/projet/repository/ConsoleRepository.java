package com.guillaume.projet.repository;

import com.guillaume.projet.model.Console;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConsoleRepository extends CrudRepository<Console,Integer> {
}
