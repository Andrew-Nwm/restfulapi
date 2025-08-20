package com.andrew.restfulapi.service;

import com.andrew.restfulapi.entity.Local;
import com.andrew.restfulapi.error.LocalNotFoundException;

import java.util.List;
import java.util.Optional;

public interface LocalService {

    List<Local> findAllLocals();
    Local saveLocal(Local local);
    Local updateLocal(Long id, Local local);
    void deleteLocal(Long id);
    //De todos los registros traerá solo uno, por eso es recomendable usar optional,
    // en caso de no existir, no trae nada y no se rompe la app buscando algo que no existe.
    Optional<Local> findLocalByNameWithJPQL(String name);
    Optional<Local> findByName(String name);
    Optional<Local> findByNameIgnoreCase(String name);
    Local findLocalById(Long id) throws LocalNotFoundException;
}
