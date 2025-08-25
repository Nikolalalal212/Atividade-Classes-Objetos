/*
EXERCÍCIOS 01:

Utilizando o ProjetoLivraria. Faça: 
• Instanciação de dois objetos da classe; 
• Alteração dos atributos através do objeto da classe; 
• Impressão dos atributos na tela; 
• Invocação dos métodos da classe.
*/

public class Livro {
    String titulo;
    String autor;
    double preco;
    
    void exibirInfo() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Preço: " + preco);
        System.out.println("---------------------------------");
    }
    
    void aplicarDesconto(double porcentagem){
        preco = preco - (preco *(porcentagem / 100));
        
    }
}

class ProjetoLivraria1 {
    public static void main (String[] args) {
        
        Livro livro1 = new Livro();
        Livro livro2 = new Livro();
        
        livro1.titulo = "O pequeno príncipe";
        livro1.autor = "Antoine de Saint-Exupéry";
        livro1.preco = 30;
        
        livro2.titulo = "Five Nights at Fredd's";
        livro2.autor = "Scott Cawthon";
        livro2.preco = 50;
        
        System.out.println("Informações do Livro 01: ");
        livro1.exibirInfo();
        
        System.out.println("Informações do Livro 02: ");
        livro2.exibirInfo();
        
        livro1.aplicarDesconto(10);
        livro2.aplicarDesconto(15);
        
        System.out.println("Após aplicar desconto: ");
        livro1.exibirInfo();
        livro2.exibirInfo();
    }
}