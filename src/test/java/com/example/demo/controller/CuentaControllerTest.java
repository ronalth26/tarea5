package com.example.demo.controller;

import com.example.demo.models.Cuenta;
import com.example.demo.service.CuentaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.extension.MediaType;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MockMvcBuilder;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import java.math.BigDecimal;
import java.util.Optional;
import static java.lang.reflect.Array.get;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ExtendWith(MockitoExtension.class)
public class CuentaControllerTest {
    private MockMvc mockMvc;

    @InjectMocks
    private CuentaController cuentaController;

    @Mock
    private CuentaService cuentaService;

    @BeforeEach
    void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(cuentaController).build();
    }

    @Disabled
    void obtenerCuentaPorId_CuentaExiste_Retorna200() throws Exception {

        //Arraque
        Long id = 1L;
        Cuenta cuenta = new Cuenta();
        cuenta.setId(id);
        cuenta.setSaldo(new BigDecimal("20"));

        //Cuando
        when(cuentaService.findById(id)).thenReturn(Optional.of(cuenta));

        //Asegurar
        mockMvc.perform(get("/api/v1/cuentas/{id}", id)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.saldo").value(20));
    }
}



