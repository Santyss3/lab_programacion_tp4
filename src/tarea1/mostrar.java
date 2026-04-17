package tarea1;

public class mostrar {

	public static void main(String[] args) {
		Persona g;
		g=new Persona();
		g.setNombre("Santiago");
		g.setEdad(17);
		g.setEmail("santiago@gmail.com");
		
		
		System.out.println("el nombre es "+ g.toString() +"  ¿Santiago es MAyor?  "+ g.sosMayor()+" cantidad de letras que se repiten en su nombre:"+g.repeticionesDeLetra('a'));
		
		

	}

}
