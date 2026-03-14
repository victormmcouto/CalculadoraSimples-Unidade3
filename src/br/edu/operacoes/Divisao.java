package br.edu.operacoes;

import br.edu.operacoes.exceptions.DivisaoPorZeroException;

public class Divisao extends OperacaoMatematica {

	@Override
	public double calcular(double a, double b) throws DivisaoPorZeroException {
		if (b == 0) {
			throw new DivisaoPorZeroException("Não é possível dividir por zero!");
		}
		return a / b;
	}

}
