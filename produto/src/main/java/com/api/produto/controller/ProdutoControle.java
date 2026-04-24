package com.api.produto.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.api.produto.modelo.ProdutoModelo;
import com.api.produto.repository.ProdutoRepositorio;



@RequestMapping("/api")
@RestController
public class ProdutoControle {

    //Ações
    @Autowired
    private ProdutoRepositorio acoes;

    //Listar Produto
    public @ResponseBody List<ProdutoModelo> listar(){
        return acoes.findAll();
    }

}
