package com.example.europecountries.controller;

import com.example.europecountries.model.Country;
import com.example.europecountries.service.CountryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/countries")
@Tag(name = "Countries", description = "Country management APIs")
@CrossOrigin(origins = "*") // allow cors for all origins in this case
public class CountryController {

    @Autowired
    private CountryService countryService;

    /**
     * GET /api/countries
     */
    @Operation(summary = "Get all countries", description = "Retrieves a list of all countries stored in the database")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved list", content = @Content(schema = @Schema(implementation = Country.class)))
    })
    @GetMapping
    public ResponseEntity<List<Country>> getAllCountries() {
        List<Country> countries = countryService.getAllCountries();
        return ResponseEntity.ok(countries);
    }

    /**
     * GET /api/countries/{id}
     */
    @Operation(summary = "Get a country by ID", description = "Retrieves a country with the specified ID, including its cities")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Country found", content = @Content(schema = @Schema(implementation = Country.class))),
            @ApiResponse(responseCode = "404", description = "Country not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Country> getCountryById(@Parameter(description = "ID of the country to retrieve") @PathVariable Long id) {
        return countryService.getCountryById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * GET /api/countries/by-city/{cityId}
     */
    @Operation(summary = "Get country by city ID", description = "Retrieve the country that contains a city with the specified ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Country found", content = @Content(schema = @Schema(implementation = Country.class))),
            @ApiResponse(responseCode = "404", description = "City or country not found")
    })
    @GetMapping("/by-city/{cityId}")
    public ResponseEntity<Country> getCountryByCityId(@Parameter(description = "ID of the city to find its country") @PathVariable Long cityId) {
        return countryService.getCountryByCityId(cityId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * POST /api/countries
     */
    @Operation(summary = "Create a new country", description = "Creates a new country with the provided details")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Country created successfully", content = @Content(schema = @Schema(implementation = Country.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PostMapping
    public ResponseEntity<Country> createCountry(@Parameter(description = "Country object to be created") @RequestBody Country country) {
        Country savedCountry = countryService.createCountry(country);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCountry);
    }

    /**
     * PUT /api/countries/{id}
     */
    @Operation(summary = "Update a country by ID", description = "Updates the details of a country with the specified ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Country updated successfully", content = @Content(schema = @Schema(implementation = Country.class))),
            @ApiResponse(responseCode = "404", description = "Country not found")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Country> updateCountry(
            @Parameter(description = "ID of the country to update") @PathVariable Long id,
            @Parameter(description = "Updated country object") @RequestBody Country countryDetails) {
        try {
            Country updatedCountry = countryService.updateCountry(id, countryDetails);
            return ResponseEntity.ok(updatedCountry);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * DELETE /api/countries/{id}
     */
    @Operation(summary = "Delete a country by ID", description = "Deletes a country with the specified ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Country deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Country not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCountry(@Parameter(description = "ID of the country to delete") @PathVariable Long id) {
        try {
            countryService.deleteCountry(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}