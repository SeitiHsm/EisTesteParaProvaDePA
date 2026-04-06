package com.Prova.Crud.repositories;

import com.Prova.Crud.models.TransformersModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransformersRepository extends JpaRepository<TransformersModel, Long> {
}
