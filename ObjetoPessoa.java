package exercicios;

public class ObjetoPessoa {

	    public static void main(String[] args) {
	        
	        Pessoa pessoa1 = new Pessoa("Tom Cruise", 60, "Califórnia, USA", "Ator", "123.456.789-00", "12.345.678-9");
	        Pessoa pessoa2 = new Pessoa("Messi", 35, "Miami, USA", "Jogador de futebol", "987.654.321-00", "98.765.432-1");
	        
	        
	        System.out.println("=== PESSOA 1 ===");
	        pessoa1.apresentarse();
	        pessoa1.trabalhar();
	        pessoa1.mostrarDocumentos();
	        System.out.println();
	        
	        System.out.println("=== PESSOA 2 ===");
	        pessoa2.apresentarse();
	        pessoa2.trabalhar();
	        pessoa2.mostrarDocumentos();
	        System.out.println();
	        
	        System.out.println("=== INFORMAÇÕES COMPLETAS ===");
	        pessoa1.mostrarInfo();
	    }
	}

