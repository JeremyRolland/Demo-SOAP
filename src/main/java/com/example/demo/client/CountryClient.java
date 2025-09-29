package com.example.demo.client;

import org.springframework.ws.client.core.support.WebServiceGatewaySupport;
import org.springframework.ws.soap.client.core.SoapActionCallback;

import com.example.demo.wsdl.countries.GetCountryRequest;
import com.example.demo.wsdl.countries.GetCountryResponse;


// Client SOAP qui envoie la requête et reçoit la réponse
public class CountryClient extends WebServiceGatewaySupport {

    public GetCountryResponse getCountry(String country) {
        GetCountryRequest request = new GetCountryRequest();
        request.setName(country);

        // Envoi de la requête SOAP avec l'action appropriée
        return (GetCountryResponse) getWebServiceTemplate()
                .marshalSendAndReceive("http://localhost:8080/ws",
                        request,
                        new SoapActionCallback("http://spring.io/guides/gs-producing-web-service/GetCountryRequest"));
    }
}
