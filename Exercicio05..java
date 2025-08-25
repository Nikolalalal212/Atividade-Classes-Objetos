/*
EXERCÍCIOS 05:

Crie um projeto chamado ProjetoCarro e construa nele a classe Carro, contendo os atributos: 
• marca (String)
 • modelo (String)
 • ano (int)
 A classe deve ter métodos para:
 • Mostrar as informações do carro.
 • Ligar o carro (exibir uma mensagem na tela).
 Em seguida :
 1. Crie dois objetos da classe Carro.
 2. Altere os atributos de um dos objetos.
 3. Mostre os valores modificados na tela.
 4. Chame os métodos da classe usando o objeto
*/

public class Carro {
    
    String marca;  
    String modelo; 
    int ano;       

    void mostrarInfo() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
        System.out.println("-------------------------");
    }

    void ligar() {
        System.out.println("O carro " + marca + " " + modelo + " está ligado!");
    }
}

class ProjetoCarro {
    public static void main(String[] args) {
       
        Carro carro1 = new Carro(); 
        Carro carro2 = new Carro(); 

        
        carro1.marca = "Toyota";
        carro1.modelo = "Corolla";
        carro1.ano = 2020;

       
        carro2.marca = "Honda";
        carro2.modelo = "Civic";
        carro2.ano = 2019;

        
        System.out.println("Informações do Carro 1:");
        carro1.mostrarInfo();

        System.out.println("Informações do Carro 2:");
        carro2.mostrarInfo();

        
        carro2.marca = "Ford";
        carro2.modelo = "Focus";
        carro2.ano = 2022;

      
        System.out.println("Carro 2 após alterações:");
        carro2.mostrarInfo();

        
        carro1.ligar(); 
        carro2.ligar(); 
    }
}
