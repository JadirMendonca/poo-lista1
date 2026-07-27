package src;

public class Ex01 {

/*Crie um programa que recebe três nomes quaisquer por meio da 
* linha de execução do programa, e os imprima na tela da seguinte 
* maneira: o primeiro e o último nome serão impressos na primeira 
* linha um após o outro, o outro nome (segundo) será impresso na 
* segunda linha.	 */
	
	public static void main(String[] args) {
		System.out.println(args[0]+" - "+args[2]);
		System.out.println(args[1]);
		System.out.println(args[1]);
	}
}
