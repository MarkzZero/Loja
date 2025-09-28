package controller;
import model.Cliente;
import fila.Fila;

public class OperacaoController {

		public OperacaoController() {}
		
		public void caixa(Fila<Object> fila) {
			
			for(int i = 0; i < 20; i++) {
				if(!fila.isEmpty()){
					try {
						Cliente cliente = (Cliente) fila.remove();
						float ValorTotal = cliente.getQuantidadePecas() * cliente.getValorPecas();
						System.out.println("valor total do cliente" + (i+1) + ": " + ValorTotal);
					} catch (Exception e) {
						System.err.println(e.getMessage());
					}
				
				
			}
			
			
		}
	}
}