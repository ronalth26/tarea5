package com.example.demo.repository;

import com.example.demo.models.Banco;

import java.util.List;

public interface BancoRepository {

    List<Banco> findAll();

    Banco findById(Long Id);

    void update(Banco banco);

}
