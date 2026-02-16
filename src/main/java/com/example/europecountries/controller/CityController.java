package com.example.europecountries.controller;

import com.example.europecountries.model.City;
import com.example.europecountries.repository.CityRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cities")
@Tag(name = "Cities", description = "City management APIs")
@CrossOrigin(origins = "*") // allow cors for all origins in this case
public class CityController {

    @Autowired
    private CityRepository cityRepository;

    @Operation(summary = "Get all cities", description = "Retrieve all cities from all countries")
    @GetMapping
    public ResponseEntity<List<City>> getAllCities() {
        return ResponseEntity.ok(cityRepository.findAll());
    }
}