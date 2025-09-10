package com.example.demo.repository;


import com.example.demo.models.Banco;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class BancoRepositoryMemoria implements BancoRepository {

    @Override
    public List<Banco> findAll() {
        return List.of();
    }

    @Override
    public Banco findById(Long Id) {
        return null;
    }

    @Override
    public void update(Banco banco) {

    }
}
