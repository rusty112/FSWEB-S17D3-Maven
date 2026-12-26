package com.workintech.zoo.controller;

import com.workintech.zoo.entity.Koala;
import com.workintech.zoo.exceptions.ZooException;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/koalas")
public class KoalaController {
    private Map<Integer, Koala> koalas;

    @PostConstruct
    public void init() {
        koalas = new HashMap<>();
    }

    @GetMapping
    public List<Koala> findAll() {
        return new ArrayList<>(koalas.values());
    }

    @GetMapping("/{id}")
    public Koala findById(@PathVariable Integer id) {
        checkExists(id);
        return koalas.get(id);
    }

    @PostMapping
    public Koala save(@RequestBody Koala koala) {
        validate(koala);
        koalas.put(koala.getId(), koala);
        return koala;
    }

    @PutMapping("/{id}")
    public Koala update(@PathVariable Integer id, @RequestBody Koala koala) {
        checkExists(id);
        koala.setId(id);
        validate(koala);
        koalas.put(id, koala);
        return koala;
    }

    @DeleteMapping("/{id}")
    public Koala delete(@PathVariable Integer id) {
        checkExists(id);
        return koalas.remove(id);
    }

    private void checkExists(Integer id) {
        if (!koalas.containsKey(id)) {
            throw new ZooException("Koala bulunamadı, id: " + id, HttpStatus.NOT_FOUND);
        }
    }

    private void validate(Koala koala) {
        if (koala.getId() == null || koala.getId() <= 0 || koala.getName() == null || koala.getName().isBlank()) {
            throw new ZooException("id ve name alanları zorunludur", HttpStatus.BAD_REQUEST);
        }
    }
}
