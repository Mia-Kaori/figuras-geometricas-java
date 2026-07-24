package paq10;

import java.util.*;

public class Ortoedro {
	
	private boolean color; // false: azul, true:verde
	private String tamanyo;
	private double ancho;
	private double altura;
	private double largo;

	
	public Ortoedro(String tamanyo, double ancho, double altura, double largo) {
		super();
		this.tamanyo = tamanyo;
		this.ancho = ancho;
		this.altura = altura;
		this.largo = largo;
	}
	
	public Ortoedro() {
		super();
	}

	
	
	public boolean isColor() {
		return color;
	}

	public void setColor(boolean color) {
		this.color = color;
	}

	public String getTamanyo() {
		return tamanyo;
	}

	public void setTamanyo(String tamanyo) {
		this.tamanyo = tamanyo;
	}

	public double getAncho() {
		return ancho;
	}

	public void setAncho(double ancho) {
		this.ancho = ancho;
	}

	public double getAltura() {
		return altura;
	}

	public void setAltura(double altura) {
		this.altura = altura;
	}

	public double getLargo() {
		return largo;
	}

	public void setLargo(double largo) {
		this.largo = largo;
	}

	
	
	
	public void asignarColor() {
		Random r = new Random();
		this.color = r.nextBoolean();
	}

	public String transformar() {
		if (this.color == false) {
			return "azul";
		} else {
			return "verde";
		}

	}

	public double superficie() {
		double total = 2 * (largo * ancho + largo * altura + altura * ancho);
		total = Math.round(total * 100.0) / 100.0;
		return total;
	}

	public double volumen() {
		double total2 = largo * ancho * altura;
		total2 = Math.round(total2 * 100.0) / 100.0;
		return total2;
	}

}
