package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Funcionario;
import entities.FuncionarioTerceirizado;

public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("=== CALCULO DE PAGAMENTO ===");

        System.out.print("Digite o nome do funcionario: ");
        String nome = sc.nextLine();

        System.out.print("Digite as horas trabalhadas: ");
        int horasTrabalhadas = sc.nextInt();

        System.out.print("Digite o valor da hora trabalhada: ");
        double valorDaHoraTrabalhada = sc.nextDouble();

        System.out.print("O funcionario é terceirizado? (s/n): ");
        char resposta = sc.next().charAt(0);

        Funcionario funcionario;

        if (resposta == 's' || resposta == 'S') {
            System.out.print("Digite a despesa adicional: ");
            double despesaAdicional = sc.nextDouble();

            funcionario = new FuncionarioTerceirizado(
                    nome,
                    horasTrabalhadas,
                    valorDaHoraTrabalhada,
                    despesaAdicional
            );
        } else {
            funcionario = new Funcionario(
                    nome,
                    horasTrabalhadas,
                    valorDaHoraTrabalhada
            );
        }

        System.out.println();
        System.out.println("=== RESULTADO ===");
        System.out.println("Funcionario: " + funcionario.getNome());
        System.out.printf("Pagamento: R$ %.2f%n", funcionario.pagamento());

        sc.close();
    }
}