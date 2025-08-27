import java.util.Scanner;
public class MeuPrimeiroPrograma{
    public static void main(String[] args) {
        String nome;
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite seu nome");
        nome = leitor.nectLine();
        System.out.println("Olá," + nome + "!");
        leitor.close();
    }
}