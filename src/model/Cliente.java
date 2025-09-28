package model;

public class Cliente {
	public String nome;
	public int QuantidadePecas; 
	public Float ValorPecas;
	public Cliente(String nome, int QuantidadePecas, Float ValorPecas) {
		this.nome = nome;
		this.QuantidadePecas = QuantidadePecas;
		this.ValorPecas = ValorPecas;
	}
	
	public String getNome() {
		return nome;
	}
	
	public int getQuantidadePecas() {
		return QuantidadePecas;
	}
	
	public Float getValorPecas() {
		return ValorPecas;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public void setQuantidadePecas(int quantidadePecas) {
		QuantidadePecas = quantidadePecas;
	}
	
	public void setValorPecas(Float valorPecas) {
		ValorPecas = valorPecas;
	}
	
//	@Override
//	public String toString() {
//		
//		return super.toString();
//	}

}
