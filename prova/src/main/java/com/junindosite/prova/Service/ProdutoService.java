package com.junindosite.prova.Service;

import com.junindosite.prova.Entity.Produto;
import com.junindosite.prova.Repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    public ProdutoRepository produtoRepository;

    public Produto save(Produto produto){
        return produtoRepository.save(produto);
    }

    public Produto findById(Long id){
        return produtoRepository.findById(id).get();
    }

    public List<Produto> findAll(){
        return produtoRepository.findAll();
    }

    public void deleteByid(Long id){
        produtoRepository.deleteById(id);
    }

    public Produto update(Long id,Produto produtoNovo){
        Produto produto = findById(id);

        produto.setNome(produtoNovo.getNome());
        produto.setPreco(produtoNovo.getPreco());
        produto.setDescricao(produtoNovo.getDescricao());
        produto.setStatus(produtoNovo.getStatus());

        return produtoRepository.save(produto);
    }

}
