package com.rym.v2.api.web.model;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class character {
    
    private dataResponse.CharactersData data = new dataResponse.CharactersData();
    private List<episodeData> episodes;

    @Getter
    @Setter
    public static class episodeData{
        
        private String name;

    }

}
