import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner en = new Scanner(System.in);

        System.out.print("Digite o tamanho da área em metros quadrados: ");
        double area = en.nextDouble();

        double litrosNecessarios = area / 3.0;

        int latas = (int) Math.ceil(litrosNecessarios / 18.0);

        double precoPorLata = 80.0;
        double precoTotal = latas * precoPorLata;

        System.out.println("Quantidade de latas a comprar: " + latas);
        System.out.println("Preço total: R$ " + precoTotal);
    }
}
