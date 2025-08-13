package com.rym.v2.api.web.model;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class response {
    
    private String type;  
    private String action;
    private String code;
    private String message;  

}
