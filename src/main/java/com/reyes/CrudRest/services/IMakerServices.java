package com.reyes.CrudRest.services;


import com.reyes.CrudRest.entities.Maker;

import java.util.List;
import java.util.Optional;

public interface IMakerServices {
    List<Maker> findAll();

    Optional<Maker> findById(Long id);

    void save(Maker maker);

    void deleteById(Long id);


}
