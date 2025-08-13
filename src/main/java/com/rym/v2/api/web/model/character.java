package com.rym.v2.api.web.model;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class character extends response {
    
    private dataResponse.CharactersData data = new dataResponse.CharactersData();

}
