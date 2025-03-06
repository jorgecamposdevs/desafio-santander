package com.inova.register.controllers;

import com.inova.register.entities.DomainsGenresEntity;
import com.inova.register.services.DomainsGenresService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@RestController
@RequestMapping("v1/genres")
@RequiredArgsConstructor
public class DomainsGenresController {

    private final DomainsGenresService domainsGenresService;

    @PostMapping
    public ResponseEntity<DomainsGenresEntity> create(@RequestBody DomainsGenresEntity domainsGenresEntity) {
        return new ResponseEntity<>(domainsGenresService.create(domainsGenresEntity), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<DomainsGenresEntity>> getAll() {
        return new ResponseEntity<>(domainsGenresService.getAll(), HttpStatus.OK);
    }
}
