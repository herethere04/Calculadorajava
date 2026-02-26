import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Número 1 :");
        double a = teclado.nextDouble();

        System.out.println("Número 2 :");
        double b = teclado.nextDouble();

        System.out.println("1- Soma, 2- Subtração, 3- Mutiplicação, 4- Divisão");
        int op = teclado.nextInt();

        if (op == 1) {
            double resultado = Soma.calcular(a, b);
            System.out.println("Resultado : " + resultado);
        } else if (op == 2) {
            double resultado = Subtracao.calcular(a, b);
            System.out.println("Resultado : " + resultado);
        } else if (op == 3) {
            double resultado = Multiplicacao.calcular(a, b);
            System.out.println("Resultado : " + resultado);
        } else if (op == 4) {
            double resultado = Divisao.calcular(a, b);
            System.out.println("Resultado :" + resultado);
        } else {
            System.out.println("Opção Inválida");
        }

    }
}