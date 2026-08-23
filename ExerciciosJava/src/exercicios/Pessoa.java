package exercicios;

public class Pessoa {
	
	String nome;
	int idade;

	public static void main(String[] args) {
	
		Pessoa pessoa1= new Pessoa();
		pessoa1.nome = "Ailton";
		pessoa1.idade = 31;
		
		System.out.println("Nome:  " + pessoa1.nome);
		System.out.println("Idade:  " + pessoa1.idade);	
	}

}
