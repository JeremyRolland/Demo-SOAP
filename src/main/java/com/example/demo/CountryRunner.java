package com.example.demo;

import com.example.demo.client.CountryClient;
import com.example.demo.wsdl.countries.GetCountryResponse;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CountryRunner implements CommandLineRunner {

    private final CountryClient client;

    public CountryRunner(CountryClient client) {
        this.client = client;
    }

    @Override
    public void run(String... args) {
        GetCountryResponse response = client.getCountry("Spain"); // ou "France"
        System.out.println("Country: " + response.getCountry().getName());
        System.out.println("Capital: " + response.getCountry().getCapital());
        System.out.println("Population: " + response.getCountry().getPopulation());
        System.out.println("Currency: " + response.getCountry().getCurrency());
    }
}