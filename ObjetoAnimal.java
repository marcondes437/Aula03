package exercicios;

public class ObjetoAnimal {
	
	    public static void main(String[] args) {
	    
	        Animal cachorro = new Animal("Cachorro", "Rex", 5, 25.5);
	        Animal gato = new Animal("Gato", "Mimi", 3, 4.2);
	        Animal leao = new Animal("Leão", "Simba", 8, 180.0);
	        Animal elefante = new Animal("Elefante", "Dumbo", 15, 5000.0);
	        
	        System.out.println("=== CACHORRO ===");
	        cachorro.mostrarInfo();
	        cachorro.emitirSom();
	        cachorro.mover();
	        cachorro.brincar();
	        cachorro.alimentar();
	        cachorro.dormir();
	        System.out.println();
	        
	        System.out.println("=== GATO ===");
	        gato.mostrarInfo();
	        gato.emitirSom();
	        gato.mover();
	        gato.brincar();
	        gato.dormir();
	        System.out.println();
	        
	        System.out.println("=== LEÃO ===");
	        leao.mostrarInfo();
	        leao.emitirSom();
	        leao.mover();
	        leao.alimentar();
	        System.out.println();
	        
	        System.out.println("=== ELEFANTE ===");
	        elefante.mostrarInfo();
	        elefante.emitirSom();
	        elefante.mover();
	        elefante.alimentar();
	    }
	}

