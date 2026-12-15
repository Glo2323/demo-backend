package com.pluralsight.demo.internship.repository;

import com.pluralsight.demo.internship.model.Game;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GameRepository extends JpaRepository<Game, Long> {

    List<Game> findByNameContaining(String name);
    List<Game> findByDescriptionContainingOrderByNameDesc(String description);

}
