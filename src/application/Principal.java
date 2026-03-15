package application;

import br.edu.operacoes.Divisao;
import br.edu.operacoes.Soma;
import br.edu.operacoes.exceptions.DivisaoPorZeroException;

public class Principal {

	public static void main(String[] args) {
		
		Soma soma = new Soma();
		Divisao div = new Divisao();
		
		double a1 = 5, b1 = 9;
		double a2 = 7, b2 = 5;
		double a3 = 7, b3 = 0;
		
		try {
			System.out.println("Demonstração soma (a = " + a1 + ", b = " + b1 + "): ");
			System.out.println(soma.calcular(a1, b1));
			System.out.println("Demonstração divisão (a = " + a2 + ", b = " + b2 + "): ");
			System.out.println(div.calcular(a2, b2));
			System.out.println("Demonstração divisão por zero (a = " + a3 + ", b = " + b3 + "): ");
			System.out.println(div.calcular(a3, b3));
		} catch (DivisaoPorZeroException e) {
			System.out.println("Erro: " + e.getMessage());
		}
	}

}
