import com.carro.entity.Carro;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a quantidade de carros a serem criados: ");
        int quantidade = sc.nextInt();

        if (quantidade >= 50) {
            System.out.println("Limite maior que 50 atingido");
        }

        Carro[] carros = new Carro[quantidade];
        double somaPrecos = 0;

        for (int i = 0; i < quantidade; i++) {
            System.out.println("\n Cadastro de Carros: ");
            System.out.println("Nome do carro: ");
            String nome = sc.next();

            System.out.println("Preco do Carro: ");
            double preco = sc.nextDouble();
            sc.nextLine();

            carros[i] = new Carro(nome, preco);


            somaPrecos += preco;
        }
        System.out.println("-----Lista de Carros Cadastrados-----");
        for (Carro carro : carros) {
            System.out.println("Nome: " + carro.nome + " Preço: " + carro.preco);
        }

        System.out.println("\nQuantidade total de carros: " + quantidade);
        System.out.println("Soma total dos preços: R$ " + somaPrecos);

        sc.close();
    }
}