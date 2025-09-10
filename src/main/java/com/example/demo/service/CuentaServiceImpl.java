package com.example.demo.service;

import com.example.demo.models.Banco;
import com.example.demo.models.Cuenta;
import com.example.demo.repository.BancoRepository;
import com.example.demo.repository.CuentaRepository;

import java.math.BigDecimal;
import java.util.Optional;

public class CuentaServiceImpl implements CuentaService {

    private final CuentaRepository cuentaRepository;
    private final BancoRepository bancoRepository;

    public CuentaServiceImpl(CuentaRepository cuentaRepository, BancoRepository bancoRepository) {
        this.cuentaRepository = cuentaRepository;
        this.bancoRepository = bancoRepository;
    }

    @Override
    public BigDecimal revisarTransferencias(Long id) {
        Banco banco = bancoRepository.findById(id);
        if (banco == null) {
            throw new RuntimeException("Banco not found");
        }
        return banco.getTotalTransferencia();
    }

    @Override
    public Optional<Cuenta> findById(Long id) {
        return cuentaRepository.findById(id);
    }

    @Override
    public BigDecimal revisarSaldo(Long id) {
        return cuentaRepository.findById(id)
                .map(Cuenta::getSaldo)
                .orElse(BigDecimal.ZERO);
    }



    @Override
    public void transferir(Long numCuentaOrigen, Long numCuentaDestino, BigDecimal monto, Long bancoId) {
        Cuenta cuentaOrigen = cuentaRepository.findById(numCuentaOrigen).orElseThrow();
        Cuenta cuentaDestino = cuentaRepository.findById(numCuentaDestino).orElseThrow();
        Banco banco = bancoRepository.findById(bancoId);

        // Actualizar saldos
        cuentaOrigen.setSaldo(cuentaOrigen.getSaldo().subtract(monto));
        cuentaDestino.setSaldo(cuentaDestino.getSaldo().add(monto));

        // Actualizar total de transferencias
        BigDecimal totalTransferencias = banco.getTotalTransferencia();
        banco.setTotalTransferencia(totalTransferencias.add(BigDecimal.ONE));

        // Persistir cambios
        cuentaRepository.update(cuentaOrigen);
        cuentaRepository.update(cuentaDestino);
        bancoRepository.update(banco);
    }
}
