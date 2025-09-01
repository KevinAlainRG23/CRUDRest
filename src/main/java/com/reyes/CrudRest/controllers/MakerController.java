package com.reyes.CrudRest.controllers;

import com.reyes.CrudRest.controllers.dto.MakerDTO;
import com.reyes.CrudRest.entities.Maker;
import com.reyes.CrudRest.entities.Product;
import com.reyes.CrudRest.services.IMakerServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Optional;

import static java.util.stream.Collectors.toList;


@RestController
@RequestMapping
public class MakerController {

@Autowired
    private IMakerServices makerservices;

@GetMapping("/find/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id){
    Optional<Maker> optionalMaker=makerservices.findById(id);

    if(optionalMaker.isPresent()){
        Maker maker = optionalMaker.get();

        MakerDTO makerDTO = MakerDTO.builder()
                .id(maker.getId())
                .name(maker.getName())
                .productList(maker.getProductList())
                .build();
        return ResponseEntity.ok(makerDTO);
    }
return ResponseEntity.notFound().build();
}


@GetMapping("/findALL")
public ResponseEntity<?> findAll(){
    List<MakerDTO> makerList= makerservices.findAll()
            .stream()
            .map( maker -> MakerDTO.builder()
                    .id(maker.getId())
                     .name(maker.getName())
                    .productList(maker.getProductList())
                    .build())
            .toList();

    return ResponseEntity.ok(makerList);
}


@PostMapping("/save")
public ResponseEntity<?> save(@RequestBody MakerDTO makerDTO) throws URISyntaxException {
    if(makerDTO.getName().isBlank()){
        return ResponseEntity.badRequest().build();
    }

    makerservices.save(Maker.builder()
                    .name(makerDTO.getName())
                            .build());


    return ResponseEntity.created(new URI("/api.maker/save")).build();
}

@PutMapping("/update/{id}")
public ResponseEntity<?> update(@PathVariable Long id, @RequestBody MakerDTO makerDTO){

    Optional<Maker> optionalMaker=makerservices.findById(id);

    if(optionalMaker.isPresent()){
        Maker maker = optionalMaker.get();
        maker.setName(makerDTO.getName());

        makerservices.save(maker);
        return ResponseEntity.ok("SE ACTUALIZO EL REGISTRO");
    }
    return ResponseEntity.notFound().build();
}



    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteById(@PathVariable Long id) {

        if (id != null) {
            makerservices.deleteById(id);
            return ResponseEntity.ok("SE ELIMINO EL REGISTRO");
        }
        return ResponseEntity.notFound().build();
    }
}
