package com.reyes.CrudRest.Repository;

import com.reyes.CrudRest.entities.Product;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Productoreposiroty extends CrudRepository<Product,Long> {


}
