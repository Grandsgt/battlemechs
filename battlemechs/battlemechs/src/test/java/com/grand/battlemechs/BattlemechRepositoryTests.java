package com.grand.battlemechs;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
public class BattlemechRepositoryTests {
    @Autowired
    private BattlemechRepository battlemechRepository;

    @Test
    public void shouldGetAllMechs() {
        battlemechRepository.save(new Battlemech(1L, "BL-6-KNT", 7000000));
        List<Battlemech> mechs = battlemechRepository.findAll();
        assertEquals(1, mechs.size());
    }
}
