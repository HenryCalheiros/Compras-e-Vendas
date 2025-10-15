/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Compra;

import Venda.*;

/**
 *
 * @author Henry
 */
public class Compra {
    private int codigo;
    private boolean precodigo;
    private String data;
    private int for_codigo;
    private int fpg_codigo;
    private float valorTotal;

    public float getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(float valorTotal) {
        this.valorTotal = valorTotal;
    }
    
    
    
    
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public int getFor_codigo() {
        return for_codigo;
    }

    public void setFor_codigo(int for_codigo) {
        this.for_codigo = for_codigo;
    }

    public int getFpg_codigo() {
        return fpg_codigo;
    }

    public void setFpg_codigo(int fpg_codigo) {
        this.fpg_codigo = fpg_codigo;
    }

    public boolean getPrecodigo() {
        return precodigo;
    }

    public void setPrecodigo(boolean precodigo) {
        this.precodigo = !precodigo;
    }
    
    
    
    
    
}
