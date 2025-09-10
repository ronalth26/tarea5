package com.example.demo.service;

import com.example.demo.models.Cuenta;
import com.example.demo.repository.BancoRepository;
import com.example.demo.repository.CuentaRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.mockito.Mockito.when;

public class CuentaServiceTest {

        @Test
        void testRevisarSaldo() {
            //Arrange
            CuentaRepository cuentaRepository = mock(CuentaRepository.class);
            BancoRepository bancoRepository = mock(BancoRepository.class);
            when(cuentaRepository.findById(201L)).thenReturn(Optional.of(new Cuenta(201, "carmen", new BigDecimal(15))));

            //Action
            CuentaServiceImpl service= new CuentaServiceImpl(cuentaRepository, bancoRepository);

            BigDecimal saldo= service.revisarSaldo(201L);

            //Verification
            Assertions.assertEquals("15", saldo.toString());
            verify(cuentaRepository).findById(201L);
        }
    }


