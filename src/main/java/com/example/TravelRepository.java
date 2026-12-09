/*
* File: TravelRepository.java
* Author: Tóth Gergely
* Copyright: 2026, Tóth Gergely
* Group: Szoft II/N
* Date: 2026-12-09
* Github: https://github.com/togethHUN/
* Licenc: MIT
*/



package com.example;

import java.util.ArrayList;
import java.util.List;

import hu.szit.resclient.ResClient;
import hu.szit.resclient.ResConvert;

public class TravelRepository implements Repository {

    final String url = "http://localhost:8000/api/destinations";

    @Override
    public List<Travel> findAll() {
        List<Travel> travelList = new ArrayList<>();

        ResClient client = new ResClient();
        String json = client.get(url);
        // System.out.println(json);
        TravelResponse response = ResConvert.toObject(json, TravelResponse.class);
        if(response.success) {
            return response.data;
        }
        return travelList;
        
        
    }
    
}
