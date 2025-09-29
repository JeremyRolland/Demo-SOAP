package com.example.demo.config;

import com.example.demo.client.CountryClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;

// Configuration du client SOAP avec marshaller JAXB
@Configuration
public class CountryConfiguration {

    // Bean pour convertir objets Java <-> XML
    @Bean
    public Jaxb2Marshaller marshaller() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        // Le package contenant les classes générées à partir du WSDL
        marshaller.setContextPath("com.example.demo.wsdl.countries");
        return marshaller;
    }

    // Bean du client SOAP avec marshaller configuré
    @Bean
    public CountryClient countryClient(Jaxb2Marshaller marshaller) {
        CountryClient client = new CountryClient();
        client.setDefaultUri("http://localhost:8080/ws"); // à adapter selon ton WSDL
        client.setMarshaller(marshaller);
        client.setUnmarshaller(marshaller);
        return client;
    }
}
