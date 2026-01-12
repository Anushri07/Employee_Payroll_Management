package com.Payroll_Portal_Service.client;

import com.Payroll_Portal_Service.exceptions.InvalidIfscException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;



@Component
public class IfscClient {

    @Autowired
     private RestTemplate restTemplate;

    public void validateIfsc(String ifsc){
        try {
            restTemplate.getForEntity(
                    "http://localhost:8089/ifsc/validate/" + ifsc,
                    String.class
            );
        } catch (Exception ex) {
            throw new InvalidIfscException(ex.getMessage());
        }
    }
}
