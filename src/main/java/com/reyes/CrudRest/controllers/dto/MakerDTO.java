package com.reyes.CrudRest.controllers.dto;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.reyes.CrudRest.entities.Product;
import jakarta.persistence.CascadeType;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class MakerDTO {


    private Long id;
    private String name;


    private List<Product> productList =new ArrayList<>();

}
