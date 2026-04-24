package com.api.produto.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.api.produto.modelo.ProdutoModelo;

public interface ProdutoRepositorio extends CrudRepository<ProdutoModelo, Integer> {

    //Listar todos os produtos
    @Override
    List<ProdutoModelo> findAll();
    // Pesquisar por código
    ProdutoModelo findByCodigo(int codigo);
    //Remover produto
    @Override
    void delete(ProdutoModelo produto);
    //Cadastrar/Alterar produto
    @Override
    <ProdMod extends ProdutoModelo> ProdMod save(ProdMod produto);
}
