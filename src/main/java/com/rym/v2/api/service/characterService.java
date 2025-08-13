package com.rym.v2.api.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.rym.v2.api.remote.apiClientRemoteService;
import com.rym.v2.api.web.model.dataResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class characterService {

    private final apiClientRemoteService remoteService;

    public dataResponse getAll(int limit) {
        dataResponse res = new dataResponse();
        res.setType("SUCCESS");
        res.setAction("CONTINUE");

        int pages = (limit / 20) + ((limit % 20 == 0) ? 0 : 1);
        int residuo = limit % 20;
        List<dataResponse.CharactersData> charactersList = new ArrayList<>();

        for (int i = 1; i <= pages; i++) {
            Map<String, Object> result = remoteService.getAll(i);

            

            if (!result.containsKey("results")) {
                System.out.println("⚠ La respuesta no contiene 'results', saltando página " + i);
                continue;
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
}
