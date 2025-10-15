package Produto;

import Categoria.Categoria;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author 2830482411035
 */
public class Produto {
    private String nome;
    private float preco;
    private int qnt;
    private String descricao;
    private int cat_codigo;
    
    
    Produto(String nome, float preco, int qnt, int cat_codigo, String desc){
        this.nome = nome;
        this.preco = preco;
        this.qnt = qnt;
        this.cat_codigo = cat_codigo;
        this.descricao = desc;
    }
    

    public String getNome(){
        return nome;
    }
    public float getPreco(){
        return preco;
    }
    public int getQnt(){
        return qnt;
    }
    public String getDescricao(){
        return descricao;
    }
    public int getCat_codigo(){
        return cat_codigo;
    }
    public void exibirProduto(){
        System.out.println(getNome() + getPreco() + getQnt()  + getDescricao() + getCat_codigo());
    }
    

    
}
