package exercicios;

public class Aviao {
	
	    private String modelo;
	    private String companhiaAerea;
	    private int capacidadePassageiros;
	    private double altitudeMaxima;
	    
	   
	    public Aviao(String modelo, String companhiaAerea, int capacidadePassageiros, double altitudeMaxima) {
	        this.modelo = modelo;
	        this.companhiaAerea = companhiaAerea;
	        this.capacidadePassageiros = capacidadePassageiros;
	        this.altitudeMaxima = altitudeMaxima;
	    }
	    
	    // Getters e Setters
	    public String getModelo() { 
	        return modelo; 
	    }
	    
	    public void setModelo(String modelo) { 
	        this.modelo = modelo; 
	    }
	    
	    public String getCompanhiaAerea() { 
	        return companhiaAerea; 
	    }
	    
	    public void setCompanhiaAerea(String companhiaAerea) { 
	        this.companhiaAerea = companhiaAerea; 
	    }
	    
	    public int getCapacidadePassageiros() { 
	        return capacidadePassageiros; 
	    }
	    
	    public void setCapacidadePassageiros(int capacidadePassageiros) { 
	        this.capacidadePassageiros = capacidadePassageiros; 
	    }
	    
	    public double getAltitudeMaxima() { 
	        return altitudeMaxima; 
	    }
	    
	    public void setAltitudeMaxima(double altitudeMaxima) { 
	        this.altitudeMaxima = altitudeMaxima; 
	    }
	    
	   
	    public void decolar() {
	        System.out.println("O avião " + modelo + " da " + companhiaAerea + " está decolando!");
	    }
	    
	    public void pousar() {
	        System.out.println("O avião " + modelo + " da " + companhiaAerea + " está pousando!");
	    }
	    
	    public void voar() {
	        System.out.println("O avião " + modelo + " está voando a " + altitudeMaxima + " metros de altitude!");
	    }
	    
	    public void embarcarPassageiros() {
	        System.out.println("Embarcando passageiros no " + modelo + " (capacidade: " + capacidadePassageiros + " passageiros)");
	    }
	    
	    public void mostrarInfo() {
	        System.out.println("Avião: " + modelo);
	        System.out.println("Companhia: " + companhiaAerea);
	        System.out.println("Capacidade: " + capacidadePassageiros + " passageiros");
	        System.out.println("Altitude Máxima: " + altitudeMaxima + " metros");
	    }
	    
	    public void aterrizar() {
	        System.out.println("O avião " + modelo + " está se preparando para aterrizar!");
	    }
	}

