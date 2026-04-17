package tarea2;

import tarea2.CuentaBancaria;

public class mostrar {

    public static void main(String[] args) {

        CuentaBancaria g = new CuentaBancaria();
        
        g.depositar(500);
        g.extraer(100);
        System.out.println(g.toString()+g.extraer(100));

    }
}
