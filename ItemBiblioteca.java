package Heranca3;

public abstract class ItemBiblioteca {
	String titulo;
	String autorOuEditora;
	int anoPublicacao;
	
	ItemBiblioteca(String titulo,String autorOuEditora, int anoPublicacao){
		this.titulo=titulo;
		this.autorOuEditora=autorOuEditora;
		this.anoPublicacao=anoPublicacao;
	}
	
	public void exibirInformacoes() {
		
	}
	public int calcularIdadePublicacao () {
		return(2025-this.anoPublicacao);
	}

}
