package com.junindosite.prova.Entity;

import com.junindosite.prova.Entity.Enum.ProdutoEnum;
import jakarta.persistence.*;

@Entity
@Table (name = "tb_tabela")
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String Nome;
    private String descricao;
    private Double preco;

    @Enumerated(EnumType.STRING)
    private ProdutoEnum status;

    public Long getId() {
        return id;
    }

    public String getNome() {
        return Nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public Double getPreco() {
        return preco;
    }

    public ProdutoEnum getStatus() {
        return status;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        Nome = nome;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public void setStatus(ProdutoEnum status) {
        this.status = status;
    }
}
