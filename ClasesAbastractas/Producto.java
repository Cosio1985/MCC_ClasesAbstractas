package com.ClasesAbastractas;

public abstract class Producto {
    protected String nombreproducto;
    protected double precioventa;
    protected double costofabrica;

    public Producto(String nombreproducto, double precioventa, double costofabrica) {
        this.nombreproducto = nombreproducto;
        this.precioventa = precioventa;
        this.costofabrica = costofabrica;
    }

    public abstract void imprimirDatos();
}