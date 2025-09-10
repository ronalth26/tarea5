package com.example.demo.service;

import com.example.demo.models.Cuenta;

import java.math.BigDecimal;
import java.util.Optional;

public interface CuentaService {
    Optional<Cuenta> findById(Long id);

    BigDecimal revisarTransferencias(Long id);

    BigDecimal revisarSaldo(Long id);

    void transferir(Long numCuentaOrigen, Long numCuentaDestino, BigDecimal monto, Long bancoId);

}
