package com.reyes.CrudRest.controllers;


import com.reyes.CrudRest.controllers.dto.ProductDTO;
import com.reyes.CrudRest.entities.Product;
import com.reyes.CrudRest.services.IProductServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/product")
public class ProductController {
@Autowired
    private IProductServices productServices;

@GetMapping("/find/{id}")
public ResponseEntity<?> findById(@PathVariable Long id){
    Optional<Product> productOptional=productServices.findById(id);

    if (productOptional.isPresent()) {
        Product product= productOptional.get();

       ProductDTO produtDTO =ProductDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .price(product.getPrice())
                .maker(product.getMaker())
                .build();

       return ResponseEntity.ok(produtDTO);
    }
return ResponseEntity.notFound().build();
}

@GetMapping("/findAll")
    public ResponseEntity<?> findAll(){
    List<ProductDTO> productList = productServices.findAll()
            .stream()
            .map(product -> ProductDTO.builder()
                    .id(product.getId())
                    .name(product.getName())
                    .price(product.getPrice())
                    .maker(product.getMaker())
                    .build())
            .toList();
    return ResponseEntity.ok(productList);
}

@PostMapping("/save")
public ResponseEntity<?> save(@RequestBody  ProductDTO productDTO) throws URISyntaxException {

    if(productDTO.getName().isBlank() || productDTO.getPrice()==null || productDTO.getMaker()==null){
        return ResponseEntity.badRequest().build();
    }

    Product product =Product.builder()
            .name(productDTO.getName())
            .price(productDTO.getPrice())
            .maker(productDTO.getMaker())
            .build();

    productServices.save(product);
    return ResponseEntity.created(new URI("/api/product/save")).build();
}

@PutMapping("/update/{id}")
public ResponseEntity<?> Update(@PathVariable Long id,@RequestBody ProductDTO productoDTO){

       Optional<Product> productOptional=productServices.findById(id);

       if(productOptional.isPresent()){
           Product product = productOptional.get();
           product.setName(productoDTO.getName());
           product.setPrice(productoDTO.getPrice());
           product.setMaker(productoDTO.getMaker());

           productServices.save(product);
           return ResponseEntity.ok("PRODUCTO ACTUALIZADO");
       }
return ResponseEntity.notFound().build();
}


@DeleteMapping("/delete/{id}")
public ResponseEntity<?> deleteById(@PathVariable Long id){

    if(id!= null){
        productServices.deleteById(id);
        return ResponseEntity.ok("PRODUCTO ELIMINADO");
    }
    return ResponseEntity.notFound().build();
}

}
