package exercicios;

public class Pessoa {

	 
	    private String nome;
	    private int idade;
	    private String endereco;
	    private String profissao;
	    private String cpf;
	    private String rg;
	    
	   
	    public Pessoa(String nome, int idade, String endereco, String profissao, String cpf, String rg) {
	        this.nome = nome;
	        this.idade = idade;
	        this.endereco = endereco;
	        this.profissao = profissao;
	        this.cpf = cpf;
	        this.rg = rg;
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
	    
	    public String getEndereco() { 
	        return endereco; 
	    }
	    
	    public void setEndereco(String endereco) { 
	        this.endereco = endereco; 
	    }
	    
	    public String getProfissao() { 
	        return profissao; 
	    }
	    
	    public void setProfissao(String profissao) { 
	        this.profissao = profissao; 
	    }
	    
	    public String getCpf() { 
	        return cpf; 
	    }
	    
	    public void setCpf(String cpf) { 
	        this.cpf = cpf; 
	    }
	    
	    public String getRg() { 
	        return rg; 
	    }
	    
	    public void setRg(String rg) { 
	        this.rg = rg; 
	        
	    }
	        public void apresentarse() {
	            System.out.println("Olá, eu sou " + nome + " e tenho " + idade + " anos.");
	        }
	        
	        public void trabalhar() {
	            System.out.println(nome + " está trabalhando como " + profissao);
	        }
	        
	        public void mostrarDocumentos() {
	            System.out.println("CPF: " + cpf + " | RG: " + rg);
	        }
	        
	        public void mostrarInfo() {
	            System.out.println("Nome: " + nome);
	            System.out.println("Idade: " + idade + " anos");
	            System.out.println("Endereço: " + endereco);
	            System.out.println("Profissão: " + profissao);
	            System.out.println("CPF: " + cpf);
	            System.out.println("RG: " + rg);
	        }
	    }

