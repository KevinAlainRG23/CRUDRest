package com.reyes.CrudRest.controllers.dto;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.reyes.CrudRest.entities.Maker;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductDTO {

    private Long id;
    private String name;
    private BigDecimal price;
private Maker maker;


}
