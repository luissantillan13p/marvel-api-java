package com.rym.v2.api.remote;

import java.util.Map;

import org.json.JSONObject;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @author Luis Santillan
 * 
 * Conexion remota a la api de marvel
 * 
 * @since 12/07/2024
 */
@FeignClient(name = "rym", url = "${url.rym}")
public interface apiClient {

     @GetMapping("/character")
     public Map<String,Object> getAll(@RequestParam(value = "page") int page);
    
     @GetMapping("/character/{id}")
     public Map<String,Object> getById( @PathVariable Long id );

     @GetMapping("/episode/{id}")
     public Map<String,Object> getEpisodeById( @PathVariable Long id );
} 
