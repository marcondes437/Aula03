package exercicios;

public class ObjetoAviao {
	
	    public static void main(String[] args) {
	   
	        Aviao aviao1 = new Aviao("Boeing 737", "LATAM", 180, 12000.0);
	        Aviao aviao2 = new Aviao("Airbus A320", "GOL", 174, 11500.0);
	        
	        System.out.println("=== AVIÃO 1 ===");
	        aviao1.mostrarInfo();
	        aviao1.embarcarPassageiros();
	        aviao1.decolar();
	        aviao1.voar();
	        aviao1.pousar();
	        System.out.println();
	        
	        System.out.println("=== AVIÃO 2 ===");
	        aviao2.mostrarInfo();
	        aviao2.embarcarPassageiros();
	        aviao2.decolar();
	        aviao2.voar();
	        aviao2.aterrizar();
	        aviao2.pousar();
	    }
	}

