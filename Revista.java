package Heranca3;

public class Revista extends ItemBiblioteca{
	int numeroEdicao;
	Revista(String titulo,String autorOuEditora, int anoPublicacao,int numeroEdicao) {
		super(titulo,autorOuEditora,anoPublicacao);
		this.numeroEdicao=numeroEdicao;
	}
	@Override
	public void exibirInformacoes() {
		System.out.println("\nRevista:" +this.titulo + "\nEditora:" +this.autorOuEditora +"\nAno: " +this.anoPublicacao + "\nEdicao:" +this.numeroEdicao);
	}

}
