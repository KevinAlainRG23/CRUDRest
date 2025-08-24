package com.reyes.CrudRest.services;


import com.reyes.CrudRest.entities.Product;

import java.util.List;
import java.util.Optional;

public interface IProductServices {
   List<Product> findAll();
   Optional<Product> finById( Long id);

       void save(Product product);

       void daleteByid(Long id);



}
