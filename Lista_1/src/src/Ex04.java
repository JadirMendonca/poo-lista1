package src;

public class Ex04 {
	/*Crie um programa que receba quatro valores quaisquer 
	 * e mostre a média e soma entre eles 
	 */
	
	public static void main(String[] args) {
		
		int v1= Integer.parseInt(args[0]);
		int v2= Integer.parseInt(args[1]);
		int v3= Integer.parseInt(args[2]);
		int v4= Integer.parseInt(args[3]);
				
		int soma= (v1+v2+v3+v4);
		int media = soma/4;
		
		System.out.println("Soma  >> "+soma);
		System.out.println("Média >> "+media);
		
	}
}
