package com.reyes.CrudRest.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="productos")



public class Product {

 @Id
 @GeneratedValue(strategy= GenerationType.IDENTITY)

private Long id;
private String name;
private BigDecimal price;

@ManyToMany
@JoinColumn(name="id_fabricante", nullable=false)
@JsonIgnore
private Maker maker;



}
