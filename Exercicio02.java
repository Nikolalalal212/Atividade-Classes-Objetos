/*
EXERCÍCIOS 02:

Analise novamente a imagem da livraria e extraia deste contexto mais uma classe. 
Além disso, defina para ela: 
• três atributos, 
• dois métodos. 
Depois crie a classe definida no projeto Java.
*/

public class Cliente {
    String nome;
    String email;
    String telefone;
    
    void exibirInfo(){
        System.out.println("Nome: " + nome);
        System.out.println("E-mail: " + email);
        System.out.println("Telefone: " + telefone);
        System.out.println("---------------------------------");
    }
    
    void atualizarEmail(String novoEmail){
        email = novoEmail;
        System.out.println("E-mail atualizado: " + email);
        
    }
}

class ProjetoLivraria2{
    public static void main(String[] args){
        
        Cliente cliente1 = new Cliente();
        
        cliente1.nome = "Peterson";
        cliente1.email = "peterson212@gmail.com";
        cliente1.telefone = "(91) 99670-9634";
        
        System.out.println("Dados do cliente: ");
        cliente1.exibirInfo();
        
        cliente1.atualizarEmail("peterson.dossantos212@gmail.com");
        
        System.out.println("Dados do cliente atualizado: ");
        cliente1.exibirInfo();
    }
}