/* 
EXERCÍCIOS 03:

Crie um projeto chamado ProjetoAluno e construa nele a classe Aluno, contendo os atributos: 
• nome (String)
 • matricula (int)
 • notaAv1 (double)
 • notaAv2 (double)
 A classe deve ter métodos para:
 • Mostrar os dados do aluno.
 • Calcular a média
 • Verificar aprovação, de acordo com as regras da UNAMA.
 Em seguida:
 1. Crie dois objetos da classe Aluno.
 2. Atualize a nota de um aluno.
 3. Mostre os dados atualizados.
 4. Chame o método para verificar se está aprovado.
 5. Utilize a função calcular média dentro de verificar aprovação para saber se o aluno passou.
 */
 
 public class Aluno{
     String nome;
     int matricula;
     double notaAv1;
     double notaAv2;
     
     void mostrarDados() {
     System.out.println("Nome: " + nome);
     System.out.println("Matrícula: " + matricula);
     System.out.println("Nota Av1: " + notaAv1);
     System.out.println("Nota Av2: " + notaAv2);
     System.out.println("---------------------------------");
 }
 
 double calcularMedia() {
     double media = (notaAv1 + notaAv2) / 2; 
     return media;
 }
 
 void verificarAprovacao() {
     double media = calcularMedia();
     System.out.println("Média Final: " + media);
     
     if (media>=7) {
         System.out.println("Aprovado!");
        } else {
         System.out.println("Reprovado!");
        }
        System.out.println("---------------------------------");
     }
 }

 class ProjetoAluno {
    public static void main (String[] args){
        
        Aluno aluno1 = new Aluno();
        Aluno aluno2 = new Aluno();
        
        aluno1.nome = "Miguel";
        aluno1.matricula = 02412202;
        aluno1.notaAv1 = 8.5;
        aluno1.notaAv2 = 9.0;
        
        aluno2.nome = "Filipe";
        aluno2.matricula = 12489202;
        aluno2.notaAv1 = 2.0;
        aluno2.notaAv2 = 5.0;
        
        aluno2.notaAv2 = 7.5;
        
        System.out.println("Dados do Aluno 1: ");
        aluno1.mostrarDados();
        
        System.out.println("Dados do Aluno 2 (ATUALIZADO): ");
        aluno2.mostrarDados();
        
        System.out.println("Resultado do Aluno 1: ");
        aluno1.verificarAprovacao();
        
        System.out.println("Resultado do Aluno 2 ");
        aluno2.verificarAprovacao();
    }
}