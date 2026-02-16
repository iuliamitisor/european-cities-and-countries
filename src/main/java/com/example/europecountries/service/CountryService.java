package com.example.europecountries.service;

import com.example.europecountries.model.Country;
import com.example.europecountries.model.City;
import com.example.europecountries.repository.CityRepository;
import com.example.europecountries.repository.CountryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CountryService {

    @Autowired
    private CountryRepository countryRepository;

    @Autowired
    private CityRepository cityRepository;

    /**
     * List all countries stored in the database
     */
    public List<Country> getAllCountries() {
        return countryRepository.findAll();
    }

    /**
     * Get a country by given ID
     */
    public Optional<Country> getCountryById(Long id) {
        return countryRepository.findById(id);
    }

    /**
     * Given a city ID, return the country that contains that city
     */
    public Optional<Country> getCountryByCityId(Long cityId) {
        return cityRepository.findByIdWithCountry(cityId).map(City::getCountry);
    }

    /**
     * Create a new country
     */
    public Country createCountry(Country country) {
        if (country.getCities() != null && !country.getCities().isEmpty()) {
            List<City> cities = new ArrayList<>(country.getCities());
            country.getCities().clear();
            for (City city : cities) {
                country.addCity(city);
            }
        }
        return countryRepository.save(country);
    }

    /**
     * Update an existing country
     */
    public Country updateCountry(Long id, Country countryDetails) {
        Country country = countryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Country not found with id: " + id));

        country.setName(countryDetails.getName());
        country.setCode(countryDetails.getCode());
        country.setPopulation(countryDetails.getPopulation());
        country.setArea(countryDetails.getArea());
        // if cities exist
        if (countryDetails.getCities() != null) {
            country.getCities().clear();
            for (City city : countryDetails.getCities()) {
                country.addCity(city);
            }
        }

        return countryRepository.save(country);
    }

    /**
     * Remove a country with given ID
     */
    @Transactional
    public void deleteCountry(Long id) {
        Country country = countryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Country with id: " + id + " not found"));
        countryRepository.delete(country);
    }
}