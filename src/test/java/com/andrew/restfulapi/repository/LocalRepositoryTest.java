package com.andrew.restfulapi.repository;

import com.andrew.restfulapi.entity.Local;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class LocalRepositoryTest {

    @Autowired
    LocalRepository localRepository;
    @Autowired
    TestEntityManager testEntityManager;

    @BeforeEach
    void setUp() {
        Local local =
                Local.builder()
                        .name("SuperMarket")
                        .floor("Third Floor")
                        .code("spk-015-3")
                        .build();

        testEntityManager.persist(local);
    }

    @Test
    public void FindByNameIgnoreCaseFound(){
        Optional<Local> local = localRepository.findByNameIgnoreCase("SuperMarket");
        assertEquals(local.get().getName(), "SuperMarket");
        System.out.println("local = " + local.get()); //Siempre que se trabaje con optionals, hay que usar el .get()
    }

    @Test
    public void FindLocalByNameIgnoreCaseNotFound(){
        Optional<Local> local = localRepository.findByNameIgnoreCase("Cinema");
        assertEquals(local, Optional.empty());
    }
}