package exercicios;

public class Animal {
	
	    private String especie;
	    private String nome;
	    private int idade;
	    private double peso;
	    
	    
	    public Animal(String especie, String nome, int idade, double peso) {
	        this.especie = especie;
	        this.nome = nome;
	        this.idade = idade;
	        this.peso = peso;
	    }
	    
	    // Getters e Setters
	    public String getEspecie() { 
	        return especie; 
	    }
	    
	    public void setEspecie(String especie) { 
	        this.especie = especie; 
	    }
	    
	    public String getNome() { 
	        return nome; 
	    }
	    
	    public void setNome(String nome) { 
	        this.nome = nome; 
	    }
	    
	    public int getIdade() { 
	        return idade; 
	    }
	    
	    public void setIdade(int idade) { 
	        this.idade = idade; 
	    }
	    
	    public double getPeso() { 
	        return peso; 
	    }
	    
	    public void setPeso(double peso) { 
	        this.peso = peso; 
	    }
	    
	    
	    public void emitirSom() {
	        System.out.println(nome + " está emitindo som característico da espécie " + especie);
	    }
	    
	    public void mover() {
	        System.out.println(nome + " está se movendo!");
	    }
	    
	    public void alimentar() {
	        System.out.println(nome + " está se alimentando!");
	    }
	    
	    public void dormir() {
	        System.out.println(nome + " está dormindo!");
	    }
	    
	    public void mostrarInfo() {
	        System.out.println("Animal: " + nome);
	        System.out.println("Espécie: " + especie);
	        System.out.println("Idade: " + idade + " anos");
	        System.out.println("Peso: " + peso + "kg");
	    }
	    
	    public void brincar() {
	        System.out.println(nome + " está brincando!");
	    }
	}

