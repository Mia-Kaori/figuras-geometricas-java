package paq10;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Esfera e1 = new Esfera();
		e1.setAltura(1);
		e1.setRadio(1);
		e1.setTamanyo("pequeña");
		e1.asignarColor();

		System.out.println("La superficie de la esfera " + e1.getTamanyo() + " y color " + e1.transformar() + " es: "
				+ e1.superficie());

		System.out.println(
				"El volumen de la esfera " + e1.getTamanyo() + " y color " + e1.transformar() + " es: " + e1.volumen());

		System.out.println("\n");
		Esfera e2 = new Esfera();
		e2.setAltura(2);
		e2.setRadio(2);
		e2.setTamanyo("mediana");
		e2.asignarColor();
		System.out.println("La superficie de la esfera " + e2.getTamanyo() + " y color " + e2.transformar() + " es: "
				+ e2.superficie());

		System.out.println(
				"El volumen de la esfera " + e2.getTamanyo() + " y color " + e2.transformar() + " es: " + e2.volumen());

		
		System.out.println("\n");
		Esfera e3 = new Esfera();
		e3.setAltura(3);
		e3.setRadio(3);
		e3.setTamanyo("grande");
		e3.asignarColor();
		System.out.println("La superficie de la esfera " + e3.getTamanyo() + " y color " + e3.transformar() + " es: "
				+ e3.superficie());

		System.out.println(
				"El volumen de la esfera " + e3.getTamanyo() + " y color " + e3.transformar() + " es: " + e3.volumen());

		
		System.out.println("\n");
		Cilindro c1 = new Cilindro();
		c1.setAltura(1);
		c1.setRadio(1);
		c1.setTamanyo("pequeño");
		c1.asignarColor();
		System.out.println("La superficie del cilindro " + c1.getTamanyo() + " y color " + c1.transformar() + " es: "
				+ c1.superficie());

		System.out.println(
				"El volumen del cilindro " + c1.getTamanyo() + " y color " + c1.transformar() + " es: " + c1.volumen());

		
		System.out.println("\n");
		Cilindro c2 = new Cilindro();
		c2.setAltura(2);
		c2.setRadio(2);
		c2.setTamanyo("mediano");
		c2.asignarColor();
		System.out.println("La superficie del cilindro " + c2.getTamanyo() + " y color " + c2.transformar() + " es: "
				+ c2.superficie());

		System.out.println(
				"El volumen del cilindro " + c2.getTamanyo() + " y color " + c2.transformar() + " es: " + c2.volumen());

		
		System.out.println("\n");
		Cilindro c3 = new Cilindro();
		c3.setAltura(3);
		c3.setRadio(3);
		c3.setTamanyo("grande");
		c3.asignarColor();
		System.out.println("La superficie del cilindro " + c3.getTamanyo() + " y color " + c3.transformar() + " es: "
				+ c3.superficie());

		System.out.println(
				"El volumen del cilindro " + c3.getTamanyo() + " y color " + c3.transformar() + " es: " + c3.volumen());

		
		System.out.println("\n");
		Ortoedro d1 = new Ortoedro("pequeño", 1, 1, 1);
		d1.asignarColor();
		System.out.println("La superficie del ortoedro " + d1.getTamanyo() + " y color " + d1.transformar() + " es:  "
				+ d1.superficie());

		System.out.println(
				"El volumen de ortoedro " + d1.getTamanyo() + " y color " + d1.transformar() + " es: " + d1.volumen());

		
		System.out.println("\n");
		Ortoedro d2 = new Ortoedro("mediano", 2, 2, 2);
		d2.asignarColor();
		System.out.println("La superficie del ortoedro " + d2.getTamanyo() + " y color " + d2.transformar() + " es:  "
				+ d2.superficie());

		System.out.println(
				"El volumen de ortoedro " + d2.getTamanyo() + " y color " + d2.transformar() + " es: " + d2.volumen());

		
		System.out.println("\n");
		Ortoedro d3 = new Ortoedro("grande", 3, 3, 3);
		d3.asignarColor();
		System.out.println("La superficie del ortoedro " + d3.getTamanyo() + " y color " + d3.transformar() + " es:  "
				+ d3.superficie());

		System.out.println(
				"El volumen de ortoedro " + d3.getTamanyo() + " y color " + d3.transformar() + " es: " + d3.volumen());
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
