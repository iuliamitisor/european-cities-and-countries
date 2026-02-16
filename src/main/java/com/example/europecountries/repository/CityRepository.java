package com.example.europecountries.repository;

import com.example.europecountries.model.City;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CityRepository extends JpaRepository<City, Long> {

    /**
     * Find a city by ID and fetch its country
     */
    @Query("SELECT c FROM City c JOIN FETCH c.country WHERE c.id = :cityId")
    Optional<City> findByIdWithCountry(@Param("cityId") Long cityId);
}