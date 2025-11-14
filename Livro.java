package Heranca3;

public class Livro extends ItemBiblioteca{
	int numeroPaginas;
	Livro(String titulo,String autorOuEditora, int anoPublicacao, int numeroPaginas ){
		super(titulo,autorOuEditora,anoPublicacao);
		this.numeroPaginas=numeroPaginas;
		
	}
	
	@Override
	public void exibirInformacoes (){
		System.out.println("\nLivro: " +this.titulo +"\nAutor:" +this.autorOuEditora +"\nAno: " +this.anoPublicacao+"\nPaginas:" +this.numeroPaginas);
	}

}
