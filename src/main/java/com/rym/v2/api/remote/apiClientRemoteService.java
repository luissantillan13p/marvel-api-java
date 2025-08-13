package com.rym.v2.api.remote;

import lombok.RequiredArgsConstructor;

import java.util.Map;

import org.json.JSONObject;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class apiClientRemoteService {

    private final apiClient client;
 
    public Map<String,Object> getAll(int page) {        
         return client.getAll(page);
    }

    public Map<String,Object> getById(Long id) {                
        return client.getById(id);
    }

    public Map<String,Object> getEpisodeById(Long id) {                
        return client.getEpisodeById(id);
    }

}
