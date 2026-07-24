package paq10;

import java.util.*;

public class Cilindro {

	private boolean color; // false: azul, true:verde
	private String tamanyo;
	private double radio;
	private double altura;
	
	
	public Cilindro(String tamanyo, double radio, double altura) {
		super();
		this.tamanyo = tamanyo;
		this.radio = radio;
		this.altura = altura;
	}

	public Cilindro() {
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

	public double getRadio() {
		return radio;
	}

	public void setRadio(double radio) {
		this.radio = radio;
	}

	public double getAltura() {
		return altura;
	}

	public void setAltura(double altura) {
		this.altura = altura;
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
		double total = 2 * Math.PI * radio * (radio + altura);
		total = Math.round(total * 100.0) / 100.0;
		return total;
	}

	public double volumen() {
		double total2 = Math.PI * Math.pow(radio, 2) * altura;
		total2 = Math.round(total2 * 100.0) / 100.0;
		return total2;
	}

}
