package com.inova.register.controllers;

import com.inova.register.dtos.requests.DomainsExamsRequestDTO;
import com.inova.register.entities.DomainsExamsEntity;
import com.inova.register.facades.DomainsExamsFacade;
import com.inova.register.services.DomainsExamsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

import java.util.List;

@RestController
@RequestMapping("v1/domains")
@RequiredArgsConstructor
@Slf4j
public class DomainsExamsController {

    private final DomainsExamsFacade domainsExamsFacade;

    private final DomainsExamsService domainsExamsService;

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody DomainsExamsRequestDTO domainsExamsRequestDTO) {
        domainsExamsFacade.create(domainsExamsRequestDTO);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<DomainsExamsEntity>> findAll() {
        return new ResponseEntity<>(domainsExamsService.findAll(), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DomainsExamsEntity> update(@PathVariable String id,
                                                     @RequestBody DomainsExamsEntity domainsExamsEntity) {
        return new ResponseEntity<>(domainsExamsService.update(id, domainsExamsEntity), HttpStatus.CREATED);
    }

    @GetMapping("/search")
    public ResponseEntity<List<DomainsExamsEntity>> searchByName(@RequestParam(required = true, value = "name") String name) {
        List<DomainsExamsEntity> list = domainsExamsService.searchByName(name);

        if (list.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}
