package tarea3;

import tarea3.Guerrero;

public class mostrar {
	 public static void main(String[] args) {

	        Guerrero g = new Guerrero();
	        g.setArmadura(1000);
	        g.setVitalidad(1000);
	        g.mover(50,20);
	        g.recibeDaño(1100);
	        System.out.println(g.toString());

	    }
}
