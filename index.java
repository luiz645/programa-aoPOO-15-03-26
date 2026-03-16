package pasta10;



import java.util.Scanner;

public class index {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Nome do Pet:");
        String nome = sc.nextLine();

        System.out.println("Idade do Pet:");
        int idade = sc.nextInt();
        sc.nextLine();

        System.out.println("Porte do Pet:");
        String porte = sc.nextLine();

        Pet pet = new Pet(nome, idade, porte);

        System.out.println("Peso do Pet:");
        int peso = sc.nextInt();

        pet.setPeso(peso);

        pet.calcularPeso();
        pet.calcularBonus();

        System.out.println("Escolha o serviço:");
        System.out.println("1 - Banho");
        System.out.println("2 - Tosa");
        System.out.println("3 - Tosa Higiênica");
        System.out.println("4 - Banho + Tosa");

        int opcao = sc.nextInt();

        int preco = pet.precoBase();

        if (opcao == 1) {
            preco += pet.banho;
        }

        if (opcao == 2) {
            preco += pet.tosa;
        }

        if (opcao == 3) {
            preco += pet.tosa_Higienica;
        }

        if (opcao == 4) {
            preco += pet.banho_Tosa;
        }

        System.out.println("Preço final: R$ " + preco);

        sc.close();
    }
}
