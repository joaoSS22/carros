package ListaDeCarros;

import java.util.Scanner;

public class Main {


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int NumeroCarros;
        do {
            System.out.println("Por favor digite o numero maximo de carros da sua lista. Max:50");
            NumeroCarros = scanner.nextInt();
            scanner.nextLine();
        }while (NumeroCarros > 50);

         Carro[] carros = new Carro[NumeroCarros];


    for (int i = 0; i < carros.length; i++){
        System.out.println("Por favor digite o nome de seu " + (i + 1)+ " carro");
        Carro carro = new Carro();
        carro.nome = scanner.nextLine();
        System.out.println("Por favor digite a cor de seu " + (i + 1) + " carro");
        carro.cor = scanner.nextLine();
        System.out.println("Por favor digite o valor de seu " + (i + 1) + " carro");
        carro.valor = scanner.nextDouble();
        carros[i] = carro;


        scanner.nextLine();
    }

    for (int i = 0; i < carros.length; i++){
        carros[i].imprimirCarros();
    }
    System.out.println("Você tem um total de " + carros.length + " carros");
    double ValorTotal = 0;
    for (int i = 0; i < carros.length; i++){
    ValorTotal = carros[i].valor + ValorTotal;
    }
        System.out.println("Todos os seus carros juntos valem " + ValorTotal);
    }
}
