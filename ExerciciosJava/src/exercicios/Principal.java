package exercicios;

public class Principal {

	public static void main(String[] args) {
		
		Produto produto1 = new Produto();
		Aluno aluno1= new Aluno();
		
		produto1.nome = "Notebook";
		produto1.preco = 3.00;
		produto1.marca = "asus";
		
		aluno1.nome = "Ailton";
		aluno1.idade = 32;
		
		System.out.println(produto1.nome);
		System.out.println(produto1.preco);
		System.out.println(produto1.marca);
		System.out.println(aluno1.nome);
		System.out.println(aluno1.idade);
	
		// TODO Auto-generated method stub

	}

}
