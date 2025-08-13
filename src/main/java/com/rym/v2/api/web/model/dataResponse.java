package com.rym.v2.api.web.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_DEFAULT)
public class dataResponse extends response {
    
    private int items;
    private List<CharactersData> characters;

    @Getter
    @Setter
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class CharactersData {
    private int id;
    private String name;
    private String status;
    private String origin;
    private String image;
    private List<episodeData> episodes;

        @Getter
        @Setter
        public static class episodeData {
            private String name;
        }

    }
}
