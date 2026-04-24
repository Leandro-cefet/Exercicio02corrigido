package Calculadora;

import java.util.Scanner;

public class TesteCalculadora {

	public static void main(String[] args) {
		
		  Scanner leia = new Scanner(System.in);
		  
		  Calculadora calc = new Calculadora();

		  int opcao;

		       do {
		            System.out.println("\n\tMENU CALCULADORA\n");
		            System.out.println("\t1 - Somar");
		            System.out.println("\t2 - Subtrair");
		            System.out.println("\t3 - Dividir");
		            System.out.println("\t4 - Multiplicar");
		            System.out.println("\t0 - Sair\n");
		            System.out.print("  Escolha uma opção: ");
		            
		            opcao = leia.nextInt();

		            if (opcao >= 1 && opcao <= 4) {
		                System.out.print("\n  Digite o primeiro número: ");
		                double a = leia.nextDouble();

		                System.out.print("\n  Digite o segundo número: ");
		                double b = leia.nextDouble();

		                double resultado = 0;

		                switch (opcao) {
		                    case 1:
		                        resultado = calc.somar(a, b);
		                        break;
		                    case 2:
		                        resultado = calc.subtrair(a, b);
		                        break;
		                    case 3:
		                        resultado = calc.dividir(a, b);
		                        break;
		                    case 4:
		                        resultado = calc.multiplicar(a, b);
		                        break;
		                }

		                System.out.println("\n  Resultado: " + resultado);
		            } 
		            
		            else if (opcao != 0) {
		                System.out.println("\n  Opção inválida!");
		            }

		      } 
		       
		           while (opcao != 0);

		           System.out.println("\n  Encerrando o programa...");
		           System.out.println("\n  Programa finalizado");

		           leia.close();
		    }
		}
	


