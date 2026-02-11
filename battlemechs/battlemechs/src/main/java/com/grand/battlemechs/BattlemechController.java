package com.grand.battlemechs;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class BattlemechController {
    @Autowired
    private BattlemechRepository battlemechRepository;

    @GetMapping
    public List<Battlemech> getAllMechs() {
        return battlemechRepository.findAll();
    }

    @PostMapping
    public Battlemech createMech(@RequestBody Battlemech battlemech) {
        return battlemechRepository.save(battlemech);
    }
}
