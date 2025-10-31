package com.github.CauaACC.mvc.controller;

import com.github.CauaACC.mvc.model.Produto;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private List<Produto> produtos = new ArrayList<>();
    private Long nextId = 1L;

    public ProdutoController() {
        produtos.add(new Produto(nextId++, "Teclado", 120.0));
        produtos.add(new Produto(nextId++, "Mouse", 80.0));
        produtos.add(new Produto(nextId++, "Monitor", 950.0));
    }

    // GET - todos os produtos
    @GetMapping
    public List<Produto> listarTodos() {
        return produtos;
    }

    // GET - produto por ID
    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable Long id) {
        return produtos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // GET - busca por nome (query/filtro)
    @GetMapping("/search")
    public List<Produto> buscarPorNome(@RequestParam String nome) {
        return produtos.stream()
                .filter(p -> p.getNome().toLowerCase().contains(nome.toLowerCase()))
                .collect(Collectors.toList());
    }

    // POST - adicionar novo produto
    @PostMapping
    public Produto adicionar(@RequestBody Produto novo) {
        novo.setId(nextId++);
        produtos.add(novo);
        return novo;
    }

    // DELETE - remover produto
    @DeleteMapping("/{id}")
    public String remover(@PathVariable Long id) {
        boolean removido = produtos.removeIf(p -> p.getId().equals(id));
        return removido ? "Produto removido com sucesso!" : "Produto não encontrado!";
    }
}
