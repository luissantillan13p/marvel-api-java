package com.rym.v2.api.web.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rym.v2.api.service.characterService;
import com.rym.v2.api.web.model.character;
import com.rym.v2.api.web.model.dataResponse;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping("/v1/character")
public class characterController {

    private final characterService service;
    
    @GetMapping("")
    public ResponseEntity<?> getAllCharacters(@RequestParam(required = false, defaultValue = "25") int limit) {
        dataResponse response = new dataResponse();
        try {
            
            response = service.getAll(limit);
            
            return  new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            response = service.getAll(limit);
            return  new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCharacterById(@PathVariable Long id) {
        character response = new character();
        try {
            
            response = service.getById(id);
            
            return  new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            
            return  new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }
}
