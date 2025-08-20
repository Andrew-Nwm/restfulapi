package com.andrew.restfulapi.repository;

import com.andrew.restfulapi.entity.Local;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

//Solicita la tabla con la que estamos trabajando y el tipo de dato de la primary key
public interface LocalRepository extends JpaRepository<Local, Long> {

    //Consulta con JPQL
    @Query("SELECT l FROM Local l WHERE l.name = :name")
    Optional<Local> findLocalByNameWithJPQL(String name);

    //Consulta con Inversión de Control
    Optional<Local> findByName(String name);


    Optional<Local> findByNameIgnoreCase(String name);

    Local findLocalById(Long id);
}
