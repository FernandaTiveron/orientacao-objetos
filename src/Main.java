import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Carro[] carros = new Carro[50];

        int quantidade;

        do {
            System.out.print("Quantos carros deseja cadastrar? (máximo 50): ");
            quantidade = scanner.nextInt();
            scanner.nextLine();

        } while (quantidade < 1 || quantidade > 50);

        double somaPrecos = 0;

        for (int i = 0; i < quantidade; i++) {

            System.out.println("\nCarro " + (i + 1));

            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            System.out.print("Preço: ");
            double preco = scanner.nextDouble();
            scanner.nextLine();

            carros[i] = new Carro(nome, preco);

            somaPrecos += preco;
        }

        System.out.println("\n===== CARROS CADASTRADOS =====");

        for (int i = 0; i < quantidade; i++) {
            System.out.println(carros[i].getNome());
        }

        System.out.println("\nQuantidade de carros criados: " + quantidade);
        System.out.println("Valor total dos carros: R$ " + somaPrecos);

        scanner.close();
    }
}