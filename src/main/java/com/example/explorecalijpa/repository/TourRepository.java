package com.example.explorecalijpa.repository;

import com.example.explorecalijpa.model.Difficulty;
import com.example.explorecalijpa.model.Tour;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TourRepository extends JpaRepository<Tour, Integer> {
    Optional<List<Tour>> findByDifficulty(Difficulty difficulty);

    Optional<List<Tour>> findByTourPackageCode(Difficulty difficulty);
}
