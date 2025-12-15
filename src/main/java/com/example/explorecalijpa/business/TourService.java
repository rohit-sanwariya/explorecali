package com.example.explorecalijpa.business;

import com.example.explorecalijpa.model.Difficulty;
import com.example.explorecalijpa.model.Region;
import com.example.explorecalijpa.model.Tour;
import com.example.explorecalijpa.model.TourPackage;
import com.example.explorecalijpa.repository.TourPackageRepository;
import com.example.explorecalijpa.repository.TourRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TourService {
    private TourRepository tourRepository;
    private TourPackageRepository tourPackageRepository;

    public TourService(TourPackageRepository tourPackageRepository, TourRepository tourRepository) {
        this.tourPackageRepository = tourPackageRepository;
        this.tourRepository = tourRepository;
    }

    public Tour createTour(
            String title,
            String description,
            String blurb,
            Integer price,
            String duration,
            String bullets,
            String keywords,
            String tourPackageName,
            Difficulty difficulty,
            Region region
    ){
        TourPackage tourPackage = tourPackageRepository.findByName(tourPackageName)
                .orElseThrow(()-> new RuntimeException("Tour package does not exist: " + tourPackageName));
        return tourRepository.save(
                new Tour(
                        title,
                        description,
                        blurb,
                        price,
                        duration,
                        bullets,
                        keywords,
                        tourPackage,
                        difficulty,
                        region
                )
        );
    }


    public List<Tour> lookupAll(){
        return tourRepository.findAll();
    }
    public List<Tour> lookUpByDifficulty(Difficulty difficulty){
        return tourRepository.findByDifficulty(difficulty).orElseThrow(
                () -> new RuntimeException("No tours found for difficulty: " + difficulty)
        );
    }
    public List<Tour> lookUpByTourPackageCode(Difficulty difficulty){
        return tourRepository.findByTourPackageCode(difficulty).orElseThrow(
                () -> new RuntimeException("No tours found for difficulty: " + difficulty)
        );
    }



}
