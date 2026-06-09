package com.exemplo.gestaopessoas2026.controller;

import com.exemplo.gestaopessoas2026.exceptions.AcessoNaoAutorizadoException;
import com.exemplo.gestaopessoas2026.exceptions.RequisicaoInvalidaException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/teste")
public class TesteExcecoesController {

    @GetMapping("/int/{v1}")
    public String testeErroInterno(@PathVariable("v1") String v1) {
        if ("erro".equalsIgnoreCase(v1)) {
            throw new RuntimeException("Erro interno simulado");
        }
        return "Requisição processada com sucesso: " + v1;
    }

    @GetMapping("/bad/{v1}")
    public String testeBadRequest(@PathVariable("v1") String v1) {
        if ("bad".equalsIgnoreCase(v1)) {
            throw new RequisicaoInvalidaException("Requisição inválida simulada");
        }
        return "Requisição processada com sucesso: " + v1;
    }

    @GetMapping("/nao/{v1}")
    public String testeNaoAutorizado(@PathVariable("v1") String v1) {
        if ("nao".equalsIgnoreCase(v1)) {
            throw new AcessoNaoAutorizadoException("Acesso não autorizado simulado");
        }
        return "Requisição processada com sucesso: " + v1;
    }
}
