package com.rym.v2.api.web.model;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class dataResponse extends response {
    
    private int items;
    private List<CharactersData> characters;

    @Getter
    @Setter
    public static class CharactersData {
    private int id;
    private String name;
    private String status;
    private String origin;
    private String image;

    }
}
