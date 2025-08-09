import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.println("Digite um número: ");
        int firstNumber = scan.nextInt();

        System.out.println("Digite um número maior que o anterior: ");
        int secondNumber = scan.nextInt();

        //Check if the second number is greater than the first.
        if (secondNumber <= firstNumber){
            do{
                System.out.println("O segundo número deve ser maior que o anterior:" );
                secondNumber = scan.nextInt();
            }while (secondNumber <= firstNumber);
        }

        System.out.println("Digite 0 para escolher PAR e 1 para escolher ÍMPAR");
        var imparPar = scan.nextInt();

        //Prints the range of numbers according to the selected option.
        switch (imparPar) {
            case 0:
            for (int i = firstNumber; i <= secondNumber; i++) {
                if (i % 2 == 0) System.out.println("Número par: " + i);
            }
            break;

            case 1:
                for (int j = firstNumber; j <= secondNumber; j++) {
                    if (j % 2 != 0) System.out.println("Número ímpar: " + j);
                }
                break;
                default:
                    System.out.println("Escolha apenas 0 ou 1!");
        }

    }
}