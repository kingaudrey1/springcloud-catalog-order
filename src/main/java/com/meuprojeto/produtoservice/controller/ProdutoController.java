package com.meuprojeto.produtoservice.controller;

import com.meuprojeto.produtoservice.model.Produto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;


public class ProdutoController {

    @GetMapping("/produtos")
    public List<Produto> listarProdutos() {
        return Arrays.asList(
                new Produto(1L, "Produto A", 10.0),
                new Produto(2L, "Produto B", 20.0)
        );
    }
}
