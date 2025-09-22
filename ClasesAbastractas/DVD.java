package com.ClasesAbastractas;

public class DVD extends Producto {
    public DVD(String nombreproducto, double precioventa, double costofabrica) {
        super(nombreproducto, precioventa, costofabrica);
    }

    @Override
    public void imprimirDatos() {
        System.out.println("Nombre del producto: " + nombreproducto);
        System.out.println("Precio de venta: " + precioventa);
        System.out.println("Costo de fábrica: " + costofabrica);
        System.out.println();
    }
}