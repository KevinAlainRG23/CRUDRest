package com.reyes.CrudRest.Repository;

import com.reyes.CrudRest.entities.Maker;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Makerrepository extends CrudRepository<Maker, Long> {




}
