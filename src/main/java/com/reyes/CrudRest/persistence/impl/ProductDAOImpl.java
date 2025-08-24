package com.reyes.CrudRest.persistence.impl;


import com.reyes.CrudRest.Repository.Productoreposiroty;
import com.reyes.CrudRest.entities.Product;
import com.reyes.CrudRest.persistence.IProductDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class ProductDAOImpl implements IProductDAO {

@Autowired
    private Productoreposiroty productoreposiroty;


    @Override
    public List<Product> findAll() {
        return (List<Product>) productoreposiroty.findAll();
    }

    @Override
    public Optional<Product> findById(Long id) {
        return productoreposiroty.findById(id);
    }

    @Override
    public void save(Product product) {
productoreposiroty.save(product);
    }

    @Override
    public void deleteById(Long id) {
productoreposiroty.deleteById(id);
    }
}
