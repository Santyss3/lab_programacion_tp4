package tarea2;

public class CuentaBancaria {
private String titular;
private double saldo;
private int cantidadDepositos;
private int cantidadExtracciones;
public String getTitular() {
	return titular;
}
public double getSaldo() {
	return saldo;
}
public int getCantidadDepositos() {
	return cantidadDepositos;
}
public int getCantidadExtracciones() {
	return cantidadExtracciones;
}
public void setTitular(String titular) {
	this.titular = titular;
}



public void depositar(double cantidad) {
	saldo +=cantidad;
	
	cantidadDepositos+=1;
}
@Override
public String toString() {
	return "CuentaBancaria [titular=" + titular + ", saldo=" + saldo + ", cantidadDepositos=" + cantidadDepositos
			+ ", cantidadExtracciones=" + cantidadExtracciones + "]";
}
public boolean extraer(double cantidad) {
	saldo -= cantidad;
    cantidadExtracciones++;
	if(cantidad <=saldo) {
		return true;
	}
	if(cantidad > saldo) {
		return false;
		
	}
	return true;

	}
	}


