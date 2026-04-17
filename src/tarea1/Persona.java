package tarea1;

public class Persona {
	private String nombre;
	private int edad;
	private String email;
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getEdad() {
		return edad;
	}
	public void setEdad(int edad) {
		this.edad = edad;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	@Override
	public String toString() {
		return "Persona [nombre=" + nombre + ", edad=" + edad + ", email=" + email + "]";
	}
	public boolean sosMayor() {
		if(this.edad>=18) {
			return true;
		}else {
			return false;
		}
	}
	int repeticionesDeLetra(char letra) {
		char array[];
		int count=0;
		array=nombre.toCharArray();
		for(int i=0; i<nombre.length(); i++) {
			if(array[i]==letra) {
				 count +=1;
			}
		}
		return count; 
		
	}
}
