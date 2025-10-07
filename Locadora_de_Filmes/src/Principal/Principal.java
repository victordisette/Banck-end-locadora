
package Principal;


import Model.cliente;
import Model.conta;
import Model.filme;
import Model.locacao; 

public class Principal {

	public static void main(String[] args) {
	
	 	filme filme1 = new filme("O Poderoso Chefão", 1972, "Drama", 7.50);
        filme filme2 = new filme("Pulp Fiction", 1994, "Crime", 8.00);
        filme filme3 = new filme("O Senhor dos Anéis", 2001, "Fantasia", 8.50);
        filme filme4 = new filme("Matrix", 1999, "Ficção Científica", 7.00);
        filme filme5 = new filme("Forrest Gump", 1994, "Drama", 7.50);
        filme filme6 = new filme("A Origem", 2010, "Ficção Científica", 8.50);
        filme filme7 = new filme("Cidade de Deus", 2002, "Drama", 9.00);
        filme filme8 = new filme("Interestelar", 2014, "Ficção Científica", 9.50);
        filme filme9 = new filme("O Silêncio dos Inocentes", 1991, "Suspense", 7.00);
        filme filme10 = new filme("Clube da Luta", 1999, "Drama", 8.00);
        filme filme11 = new filme("Parasita", 2019, "Suspense", 9.00);

        cliente cliente1 = new cliente("Danilo Farias", "111.222.333-44", "Rua A, 123", "9999-8888");
        conta conta1 = new conta(cliente1, 1001);

        cliente cliente2 = new cliente("Ana Silva", "222.333.444-55", "Av. B, 456", "8888-7777");
        conta conta2 = new conta(cliente2, 1002);

        cliente cliente3 = new cliente("Carlos Souza", "333.444.555-66", "Praça C, 789", "7777-6666");
        conta conta3 = new conta(cliente3, 1003);

        conta1.locarFilmes(new filme[]{filme7, filme4});
        conta1.locarFilmes(new filme[]{filme1});
        conta1.locarFilmes(new filme[]{filme10, filme2, filme9});
        conta1.locarFilmes(new filme[]{filme8});

        conta2.locarFilmes(new filme[]{filme5});
        conta2.locarFilmes(new filme[]{filme3, filme6});
        conta2.locarFilmes(new filme[]{filme11});
        conta2.locarFilmes(new filme[]{filme2, filme4, filme8, filme1});
        conta2.locarFilmes(new filme[]{filme9});
        
        conta3.locarFilmes(new filme[]{filme1, filme2, filme3, filme4, filme5});
        conta3.locarFilmes(new filme[]{filme6});
        conta3.locarFilmes(new filme[]{filme7, filme8});
        conta3.locarFilmes(new filme[]{filme9, filme10, filme11});

        System.out.println("==========================================================================================");
        System.out.print(conta1.extratoHistorico());
        System.out.println("==========================================================================================");
        System.out.print(conta2.extratoHistorico());
        System.out.println("==========================================================================================");
        System.out.print(conta3.extratoHistorico());
        System.out.println("==========================================================================================");
    }
}