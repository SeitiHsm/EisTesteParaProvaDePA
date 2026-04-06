package com.Prova.Crud.services;

import com.Prova.Crud.models.TransformersModel;
import com.Prova.Crud.repositories.TransformersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/Transformers")
public class TransformersController {

    @Autowired
    private TransformersRepository repository;

    @PostMapping
    public ResponseEntity<TransformersModel> criar(@RequestBody TransformersModel transformersModel){
        TransformersModel criacao = repository.save(transformersModel);
        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(criacao.getId())
                .toUri();
        return ResponseEntity.created(uri).body(criacao);
    }

    @GetMapping
    public ResponseEntity<List<TransformersModel>> findAll(){
        List<TransformersModel> listar = repository.findAll();
        return ResponseEntity.ok().body(listar);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TransformersModel> atualizar(@PathVariable Long id, @RequestBody TransformersModel transformersModel){
        TransformersModel novoTransformer = repository.findById(id).get();

        novoTransformer.setTransformer1(transformersModel.getTransformer1());
        novoTransformer.setTransformer2(transformersModel.getTransformer2());
        novoTransformer.setTransformer3(transformersModel.getTransformer3());
        repository.save(novoTransformer);

        return ResponseEntity.ok().body(novoTransformer);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransformersModel> findById(@PathVariable Long id){
        TransformersModel buscar = repository.findById(id).get();
        return ResponseEntity.ok().body(buscar);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id){
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
