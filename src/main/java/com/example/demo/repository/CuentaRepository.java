package com.example.demo.repository;

import com.example.demo.models.Cuenta;

import java.util.List;
import java.util.Optional;

public interface CuentaRepository {

    List<Cuenta> findAll();

    Optional<Cuenta> findById(Long id);

    void update(Cuenta cuenta);
}
