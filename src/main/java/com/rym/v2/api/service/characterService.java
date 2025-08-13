package com.rym.v2.api.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rym.v2.api.remote.apiClientRemoteService;
import com.rym.v2.api.web.model.character;
import com.rym.v2.api.web.model.dataResponse;

import feign.FeignException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class characterService {

    private final apiClientRemoteService remoteService;

    public dataResponse getAll(int limit) {

        dataResponse res = new dataResponse();

        if(limit > 100 || limit < 1) {
            res.setType("ERROR");
            res.setAction("CANCEL");
            res.setCode("INVALID_LIMIT");
            res.setMessage("Provided value for limit param is invalid");
            // No establezcas el valor de items aquí para evitar que aparezca en el mensaje final
            return res;
        }
        res.setType("SUCCESS");
        res.setAction("CONTINUE");
        
        int pages = (limit / 20) + ((limit % 20 == 0) ? 0 : 1);
        int residuo = limit % 20;
        List<dataResponse.CharactersData> charactersList = new ArrayList<>();

        for (int i = 1; i <= pages; i++) {
            Map<String, Object> result = remoteService.getAll(i);

            

            if (!result.containsKey("results")) {
                res.setType("ERROR");
                res.setAction("CANCEL");
                res.setCode("INVALID_LIMIT");
                res.setMessage(result.get("error").toString());
                return res;
            }

            @SuppressWarnings("unchecked")
            List<Map<String, Object>> dataArray = (List<Map<String, Object>>) result.get("results");

            int toProcess = (i == pages && residuo > 0) ? residuo : dataArray.size();

            for (int j = 0; j < toProcess; j++) {
                Map<String, Object> characterData = dataArray.get(j);

                dataResponse.CharactersData charactersData = new dataResponse.CharactersData();
                charactersData.setId((Integer) characterData.get("id"));
                charactersData.setName((String) characterData.get("name"));
                charactersData.setStatus((String) characterData.get("status"));

                Object originObj = characterData.get("origin");
                if (originObj instanceof Map) {
                    Map<String, Object> originMap = (Map<String, Object>) originObj;
                    charactersData.setOrigin((String) originMap.getOrDefault("name", "Unknown"));
                } else {
                    charactersData.setOrigin("Unknown");
                }

                charactersData.setImage((String) characterData.get("image"));
                charactersList.add(charactersData);
            }
        }
        res.setCharacters(charactersList);
        res.setItems(charactersList.size());
        return res;
    }

    public character getById(Long id){
       character cha = new character();
       try {
        
       
         Map<String, Object> result = remoteService.getById(id);

            cha.setType("SUCCESS");
            cha.setAction("CONTINUE");
          
            dataResponse.CharactersData charactersData = new dataResponse.CharactersData();
            charactersData.setId((Integer) result.get("id"));
            charactersData.setName((String) result.get("name"));
            charactersData.setStatus((String) result.get("status"));
            Object originObj = result.get("origin");
            if (originObj instanceof Map) {
                Map<String, Object> originMap = (Map<String, Object>) originObj;
                charactersData.setOrigin((String) originMap.getOrDefault("name", "Unknown"));
            } else {
                charactersData.setOrigin("Unknown");
            }
            charactersData.setImage((String) result.get("image"));
            

            //Obtener episodios y agregarlos a una lista inclutendo el nombre del episodio y temporada
            
            List<String> episodes = (List<String>) result.get("episode");
            List<dataResponse.CharactersData.episodeData> episodeList = new ArrayList<>();
            for(String episodio :  episodes){
                String idStr = episodio.substring(episodio.lastIndexOf("/") + 1);

                Map<String, Object> episodeData = remoteService.getEpisodeById((long) Integer.parseInt(idStr));
                dataResponse.CharactersData.episodeData ep = new dataResponse.CharactersData.episodeData();
                ep.setName((String) episodeData.get("episode") + " - " + episodeData.get("name"));
                episodeList.add(ep);
            }
            charactersData.setEpisodes(episodeList);
            cha.setData(charactersData);
          
          return cha;

          } catch (FeignException e) {
            cha.setType("ERROR");
            cha.setAction("CANCEL");
            cha.setCode("INVALID_ID");
            cha.setData(null);
            String errorMsg = e.contentUTF8();
            try {
                ObjectMapper mapper = new ObjectMapper();
                Map<String, Object> errorMap = mapper.readValue(errorMsg, Map.class);
                cha.setMessage(errorMap.getOrDefault("error", errorMsg).toString());
            } catch (Exception ex) {
                cha.setMessage(errorMsg);
            }
            return cha;
       }
    }
}
