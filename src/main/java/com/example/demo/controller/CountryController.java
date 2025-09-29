package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.client.CountryClient;
import com.example.demo.wsdl.countries.GetCountryResponse;

// Contrôleur REST pour exposer une route HTTP
@RestController
public class CountryController {

    @Autowired
    private CountryClient countryClient;

    // Route GET /country?name=France
    @GetMapping("/country")
    public GetCountryResponse getCountry(@RequestParam String name) {
        // Appel du client SOAP avec le nom du pays
        return countryClient.getCountry(name);
    }
}
