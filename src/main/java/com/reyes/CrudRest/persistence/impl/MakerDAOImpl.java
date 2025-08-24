package com.reyes.CrudRest.persistence.impl;

import com.reyes.CrudRest.Repository.Makerrepository;
import com.reyes.CrudRest.entities.Maker;
import com.reyes.CrudRest.persistence.IMakerDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component

public class MakerDAOImpl implements IMakerDAO {

    @Autowired
    private Makerrepository makerrepository;

    @Override
    public List<Maker> findAll() {
        return (List<Maker>)Makerrepository.findAll();

    }

    @Override
    public Optional<Maker> findById(Long id) {
        return(List<Maker>) makerrepository.findById(id);
    }

    @Override
    public void save(Maker maker) {
makerrepository.save(maker);
    }

    @Override
    public void deleteById(Long id) {
makerrepository.deleteById(id);
    }
}
