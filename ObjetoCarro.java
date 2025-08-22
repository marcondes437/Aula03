package exercicios;

public class ObjetoCarro {
	
	    public static void main(String[] args) {
	       
	        Carro carro1 = new Carro("Toyota", "Corolla", 2023, "Prata");
	        Carro carro2 = new Carro("Honda", "Civic", 2022, "Preto");
	        
	        System.out.println("=== CARRO 1 ===");
	        carro1.mostrarInfo();
	        carro1.ligar();
	        carro1.acelerar();
	        carro1.buzinar();
	        carro1.frear();
	        carro1.desligar();
	        System.out.println();
	        
	        System.out.println("=== CARRO 2 ===");
	        carro2.mostrarInfo();
	        carro2.ligar();
	        carro2.acelerar();
	        carro2.frear();
	        carro2.desligar();
	    }
	}

