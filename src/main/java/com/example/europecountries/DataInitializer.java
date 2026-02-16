package com.example.europecountries;

import com.example.europecountries.model.City;
import com.example.europecountries.model.Country;
import com.example.europecountries.repository.CountryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private CountryRepository countryRepository;

    @Override
    public void run(String... args) throws Exception {
        Country romania = new Country("Romania", "RO", 19000000L, 238397.0);
        romania.addCity(new City("Bucharest", 1883425L, true));
        romania.addCity(new City("Cluj-Napoca", 324576L, false));
        romania.addCity(new City("Timișoara", 319279L, false));
        romania.addCity(new City("Iași", 290422L, false));
        romania.addCity(new City("Constanța", 283872L, false));
        romania.addCity(new City("Craiova", 269506L, false));

        countryRepository.save(romania);

        Country germany = new Country("Germany", "DE", 83000000L, 357022.0);
        germany.addCity(new City("Berlin", 3644826L, true));
        germany.addCity(new City("Hamburg", 1841179L, false));
        germany.addCity(new City("Munich", 1471508L, false));
        germany.addCity(new City("Cologne", 1085664L, false));
        germany.addCity(new City("Frankfurt", 753056L, false));
        germany.addCity(new City("Stuttgart", 634830L, false));
        germany.addCity(new City("Düsseldorf", 619294L, false));

        countryRepository.save(germany);


    }
}