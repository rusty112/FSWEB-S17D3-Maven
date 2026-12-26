package com.workintech.zoo.controller;

import com.workintech.zoo.entity.Kangaroo;
import com.workintech.zoo.exceptions.ZooException;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/kangaroos")
public class KangarooController {
    private Map<Integer, Kangaroo> kangaroos;

    @PostConstruct
    public void init() {
        kangaroos = new HashMap<>();
    }

    @GetMapping
    public List<Kangaroo> findAll() {
        return new ArrayList<>(kangaroos.values());
    }

    @GetMapping("/{id}")
    public Kangaroo findById(@PathVariable Integer id) {
        checkExists(id);
        return kangaroos.get(id);
    }

    @PostMapping
    public Kangaroo save(@RequestBody Kangaroo kangaroo) {
        validate(kangaroo);
        kangaroos.put(kangaroo.getId(), kangaroo);
        return kangaroo;
    }

    @PutMapping("/{id}")
    public Kangaroo update(@PathVariable Integer id, @RequestBody Kangaroo kangaroo) {
        checkExists(id);
        kangaroo.setId(id);
        validate(kangaroo);
        kangaroos.put(id, kangaroo);
        return kangaroo;
    }

    @DeleteMapping("/{id}")
    public Kangaroo delete(@PathVariable Integer id) {
        checkExists(id);
        return kangaroos.remove(id);
    }

    private void checkExists(Integer id) {
        if (!kangaroos.containsKey(id)) {
            throw new ZooException("Kangaroo bulunamadı, id: " + id, HttpStatus.NOT_FOUND);
        }
    }

    private void validate(Kangaroo kangaroo) {
        if (kangaroo.getId() == null || kangaroo.getId() <= 0 || kangaroo.getName() == null || kangaroo.getName().isBlank()) {
            throw new ZooException("id ve name alanları zorunludur", HttpStatus.BAD_REQUEST);
        }
    }
}
