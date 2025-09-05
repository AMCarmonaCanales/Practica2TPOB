package practica_2;

import java.util.Scanner;

public class DITANCIA_ENTRE_PUNTOS {
	
	public static double calcularDistancia(double x1, double x2, double y1, double y2, double x3, double y3) {
		
		return 0.0;
	}

	public static void main(String[] args) {
		
		double x1,x2,x3,y1,y2,y3;
		double p1, p2, p3;
		Scanner sc = new Scanner (System.in);
		System.out.println("ingrese las cordenadas del punto A");
		System.out.println("Lado x1");
		x1 = sc.nextDouble();
		System.out.println("Lado y1");
		y1 = sc.nextDouble();
		System.out.println("ingrese las cordenadas del punto B");
		System.out.println("Lado x2");
		x2 = sc.nextDouble();
		System.out.println("Lado y2");
		y2 = sc.nextDouble();
		System.out.println("ingrese las cordenadas del punto C");
		System.out.println("Lado x3");
		x3 = sc.nextDouble();
		System.out.println("Lado y3");
		y3 = sc.nextDouble();
		
		p1 = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
		p2 = Math.sqrt(Math.pow(x3 - x2, 2) + Math.pow(y3 - y2, 2));
		p3 = Math.sqrt(Math.pow(x1 - x3, 2) + Math.pow(y1 - y3, 2));
		
		System.out.println("Lado AB =" + p1);
		System.out.println("Lado BC =" + p2);
		System.out.println("Lado CB =" + p3);
		
		if(p1 == p2 && p2 == p3) {
			System.out.println("El triángulo es EQUILÁTERO");
		}else if(p1 == p2 || p2 == p3 || p1 == p3) {
			System.out.println("El triángulo es ISOSCELES");
		}else {
			System.out.println("El triángulo es ESCALENO");
		}
		
		
		
			
	}

}
