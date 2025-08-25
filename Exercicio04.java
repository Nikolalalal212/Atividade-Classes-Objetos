/*
EXERCÍCIOS 04:

Criar uma classe ContaBancaria que represente uma conta de banco simples, com métodos para depósito, 
saque e consulta de saldo. 
Parte 1: Criar a Classe ContaBancaria
 A classe deve ter:
 1. Atributos:
 • numeroConta (String)
 • titular (String)
 • saldo (double)
 2. Métodos:
 • depositar(double valor): aumenta o saldo.
 • sacar(double valor): diminui o saldo (se houver saldo suficiente).
 • consultarSaldo(): exibe o saldo atual.
 Parte 2: Classe Principal para Testar
 Crie uma classe Main com um método main para:
 1. Instanciar dois objetos da classe ContaBancaria (ex: conta1 e conta2).
 2	Realizar operações de depósito, saque e consulta em cada conta
 */
 
public class ContaBancaria {
    
    String numeroConta; 
    String titular;     
    double saldo;       


    void depositar(double valor) {
        saldo += valor; 
        System.out.println("Depósito de R$ " + valor + " realizado com sucesso!");
    }

    void sacar(double valor) {
        if (saldo >= valor) { 
            saldo -= valor; 
            System.out.println("Saque de R$ " + valor + " realizado com sucesso!");
        } else {
            System.out.println("Saldo insuficiente para saque de R$ " + valor);
        }
    }

    void consultarSaldo() {
        System.out.println("Saldo atual da conta (" + numeroConta + "): R$ " + saldo);
    }
}

class Main {
    public static void main(String[] args) {
        
        ContaBancaria conta1 = new ContaBancaria(); 
        ContaBancaria conta2 = new ContaBancaria(); 

        conta1.numeroConta = "12345-6";
        conta1.titular = "Mariano";
        conta1.saldo = 500.00; 

        conta2.numeroConta = "98765-4";
        conta2.titular = "Kaue";
        conta2.saldo = 1000.00; 

        System.out.println("Operações com a Conta 1:");
        conta1.consultarSaldo();   
        conta1.depositar(200.00);  
        conta1.sacar(100.00);      
        conta1.consultarSaldo();   

        System.out.println("Operações com a Conta 2:");
        conta2.consultarSaldo(); 
        conta2.depositar(500.00);  
        conta2.sacar(1500.00);     
        conta2.sacar(300.00);     
        conta2.consultarSaldo();  
    }
}
