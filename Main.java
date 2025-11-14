package Heranca3;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method 
      Livro l1 =new Livro("Harry Potter Vol 11", "J.K.Rowling", 2001, 130);
      Livro l2 =new Livro ("Batman Cavaleiro das Trevas", "Franz Miller", 1980, 330);
      Livro l3= new Livro("Vida e obra de Sunny com  imagens e fotos", "Zeneida e Thiago", 2000, 2000000000 );
      Revista r1=new Revista ("Caras","Globo", 2025, 100);
      Revista r2=new Revista("Playboy","Globo", 2023, 200);
      Livro[] acervo1= {l1,l2,l3};
      Revista[] acervo2= {r1,r2};
      for(Livro liv: acervo1) {
    	   liv.exibirInformacoes();
    	  
      }
      for(Revista rev: acervo2) {
    	  rev.exibirInformacoes();
      }
	}
	
}
