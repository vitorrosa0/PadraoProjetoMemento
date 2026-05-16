package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContaTest {

    @Test
    void deveArmazenasEstados() {
        Conta conta = new Conta();
        conta.setEstado(ContaEstadoEspecial.getInstancia());
        assertEquals(2, conta.getEstados().size());
    }

    @Test
    void deveRetornarEstadoInicial() {
        Conta conta = new Conta();
        conta.setEstado(ContaEstadoBloqueada.getInstancia());
        conta.setEstado(ContaEstadoEncerrada.getInstancia());
        conta.restauraEstado(0);
        assertEquals(ContaEstadoAtiva.getInstancia(), conta.getEstado());
    }

    @Test
    void deveRetornarEstadoAnterior() {
        Conta conta = new Conta();
        conta.setEstado(ContaEstadoInativa.getInstancia());
        conta.setEstado(ContaEstadoAtiva.getInstancia());
        conta.setEstado(ContaEstadoEncerrada.getInstancia());
        conta.restauraEstado(2);
        assertEquals(ContaEstadoAtiva.getInstancia(), conta.getEstado());
    }

    @Test
    void deveRetornarExcecaoIndiceInvalido() {
        try {
            Conta conta = new Conta();
            conta.restauraEstado(1);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Índice inválido", e.getMessage());
        }
    }

}