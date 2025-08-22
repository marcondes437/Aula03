package exercicios;

public class ObjetoCliente {
	
	    public static void main(String[] args) {
	      
	        Cliente cliente1 = new Cliente(1001, "João Silva", "(11) 99999-1234", "123.456.789-00", "12.345.678-9");
	        Cliente cliente2 = new Cliente(1002, "Maria Santos", "(11) 88888-5678", "987.654.321-00", "98.765.432-1");
	        
	        System.out.println("=== CLIENTE 1 ===");
	        cliente1.cadastrarCliente();
	        cliente1.mostrarInfo();
	        cliente1.validarDocumentos();
	        cliente1.consultarCliente();
	        System.out.println();
	        
	        System.out.println("=== CLIENTE 2 ===");
	        cliente2.cadastrarCliente();
	        cliente2.mostrarInfo();
	        cliente2.validarDocumentos();
	        cliente2.consultarCliente();
	        System.out.println();
	        
	        System.out.println("=== OPERAÇÕES ADICIONAIS ===");
	        cliente1.atualizarDados();
	        cliente2.atualizarDados();
	        System.out.println();
	        
	        
	        cliente1.removerCliente();
	    }
	}

