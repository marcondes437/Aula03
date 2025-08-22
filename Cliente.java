package exercicios;

public class Cliente {

	  
	    private int id;
	    private String nome;
	    private String telefone;
	    private String cpf;
	    private String rg;
	    
	    
	    public Cliente(int id, String nome, String telefone, String cpf, String rg) {
	        this.id = id;
	        this.nome = nome;
	        this.telefone = telefone;
	        this.cpf = cpf;
	        this.rg = rg;
	    }
	    
	    // Getters e Setters
	    public int getId() { 
	        return id; 
	    }
	    
	    public void setId(int id) { 
	        this.id = id; 
	    }
	    
	    public String getNome() { 
	        return nome; 
	    }
	    
	    public void setNome(String nome) { 
	        this.nome = nome; 
	    }
	    
	    public String getTelefone() { 
	        return telefone; 
	    }
	    
	    public void setTelefone(String telefone) { 
	        this.telefone = telefone; 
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
	    
	    
	    public void cadastrarCliente() {
	        System.out.println("Cliente " + nome + " cadastrado com sucesso!");
	        System.out.println("ID: " + id + " | CPF: " + cpf);
	    }
	    
	    public void atualizarDados() {
	        System.out.println("Dados do cliente " + nome + " atualizados com sucesso!");
	    }
	    
	    public void consultarCliente() {
	        System.out.println("=== CONSULTA CLIENTE ===");
	        System.out.println("ID: " + id);
	        System.out.println("Nome: " + nome);
	        System.out.println("Telefone: " + telefone);
	        System.out.println("CPF: " + cpf);
	        System.out.println("RG: " + rg);
	    }
	    
	    public void removerCliente() {
	        System.out.println("Cliente " + nome + " (ID: " + id + ") removido do sistema!");
	    }
	    
	    public void mostrarInfo() {
	        System.out.println("Cliente: " + nome + " | ID: " + id + " | Telefone: " + telefone);
	    }
	    
	    public void validarDocumentos() {
	        if (cpf != null && !cpf.isEmpty() && rg != null && !rg.isEmpty()) {
	            System.out.println("Documentos do cliente " + nome + " validados com sucesso!");
	        } else {
	            System.out.println("ATENÇÃO: Documentos do cliente " + nome + " estão incompletos!");
	        }
	    }
	}


