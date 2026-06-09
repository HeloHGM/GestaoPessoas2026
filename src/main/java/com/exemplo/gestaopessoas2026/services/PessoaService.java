package com.exemplo.gestaopessoas2026.services;

import com.exemplo.gestaopessoas2026.model.Pessoa;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PessoaService {

    private final AtomicLong counter = new AtomicLong();
    private final List<Pessoa> pessoas = new ArrayList<>();

    public PessoaService() {
        mockarPessoas();
    }

    private void mockarPessoas() {
        Pessoa p1 = new Pessoa();
        p1.setId(counter.incrementAndGet());
        p1.setNome("João");
        p1.setSobrenome("Silva");
        p1.setEndereco("Rua A, 123");
        p1.setGenero("Masculino");
        pessoas.add(p1);

        Pessoa p2 = new Pessoa();
        p2.setId(counter.incrementAndGet());
        p2.setNome("Maria");
        p2.setSobrenome("Souza");
        p2.setEndereco("Rua B, 456");
        p2.setGenero("Feminino");
        pessoas.add(p2);
    }

    public Pessoa buscarPorId(String id) {
        Long pessoaId = Long.parseLong(id);
        return pessoas.stream()
                .filter(p -> p.getId().equals(pessoaId))
                .findFirst()
                .orElse(null);
    }

    public List<Pessoa> buscarTodas() {
        return pessoas;
    }

    public Pessoa criar(Pessoa pessoa) {
        pessoa.setId(counter.incrementAndGet());
        pessoas.add(pessoa);
        return pessoa;
    }

    public Pessoa atualizar(Pessoa pessoa) {
        Pessoa pessoaExistente = buscarPorId(String.valueOf(pessoa.getId()));
        if (pessoaExistente != null) {
            pessoaExistente.setNome(pessoa.getNome());
            pessoaExistente.setSobrenome(pessoa.getSobrenome());
            pessoaExistente.setEndereco(pessoa.getEndereco());
            pessoaExistente.setGenero(pessoa.getGenero());
            return pessoaExistente;
        }
        return null;
    }

    public void deletar(String id) {
        Pessoa pessoa = buscarPorId(id);
        if (pessoa != null) {
            pessoas.remove(pessoa);
        }
    }
}
