package com.andrew.restfulapi.service;

import com.andrew.restfulapi.entity.Local;
import com.andrew.restfulapi.repository.LocalRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

//para los services, es común usar el springboottest porque no interactúa directamente con la data
@SpringBootTest
class LocalServiceTest {

    @Autowired
    private LocalService localService;

    @MockitoBean
    private LocalRepository localRepository;


    @BeforeEach
    void setUp() {
        Local local = Local.builder()
                .id(1L)
                .name("PetShop")
                .floor("Second Floor")
                .code("Pet-005-2")
                .build();

        Mockito.when(localRepository.findByNameIgnoreCase("PetShop")).thenReturn(Optional.of(local));
    }

    @Test
    @DisplayName("Prueba de obtención de información de un local enviando un nombre válido")
    public void FindByNameIgnoreCaseShouldFound(){
        String localName = "PetShop";
        //usamos el get porque findByNameIgnoreCase usa optional
        Local local = localService.findByNameIgnoreCase(localName).get();
        assertEquals(localName, local.getName());
        System.out.println("local = " + local);
    }
}