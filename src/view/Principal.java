package view;
import javax.swing.JOptionPane;

import controller.OperacaoController;
import fila.Fila;
import model.Cliente;


public class Principal {

	public static void main(String[] args) {
		Fila<Object> fila = new Fila<>();
		OperacaoController c = new OperacaoController();
		for(int i = 0; i < 20; i++) {
			int QuantidadePecas = Integer.parseInt(JOptionPane.showInputDialog("Insira a quantidade de peças:"));
			while(QuantidadePecas < 20 && QuantidadePecas > 50) {
				QuantidadePecas = Integer.parseInt(JOptionPane.showInputDialog("Valor inválido!! Insira a quantidade de peças:"));
			}
			
			Float ValorPecas = Float.parseFloat(JOptionPane.showInputDialog("Insira o valor de cada peça:"));
			while(ValorPecas < 5.00 || ValorPecas > 100.00) {
				ValorPecas = Float.parseFloat(JOptionPane.showInputDialog("Valor inválido! Insira o valor de cada peça:"));
			}
			
			Cliente cliente = new Cliente("Cliente" + i, QuantidadePecas, ValorPecas);
			fila.Insert(cliente);
		}
		
		c.caixa(fila);
	}

}
