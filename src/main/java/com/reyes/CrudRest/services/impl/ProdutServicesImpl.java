package com.reyes.CrudRest.services.impl;


import com.reyes.CrudRest.entities.Product;
import com.reyes.CrudRest.persistence.IProductDAO;
import com.reyes.CrudRest.services.IProductServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutServicesImpl implements IProductServices {


    @Autowired
    private IProductDAO productDAO;

    @Override
    public List<Product> findAll() {
        return productDAO.findAll() ;
    }

    @Override
    public Optional<Product> findById(Long id) {
        return productDAO.findById(id);
    }

    @Override
    public void save(Product product) {
productDAO.save(product);
    }

    @Override
    public void deleteById(Long id) {
productDAO.deleteById(id);
    }
}
