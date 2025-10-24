import java.util.Scanner;

public class CalculoSalario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        
        System.out.print("Digite quanto você ganha por hora: R$ ");
        double valorPorHora = scanner.nextDouble();
        
        
        System.out.print("Digite o número de horas trabalhadas no mês: ");
        double horasTrabalhadas = scanner.nextDouble();
        
        
        double salarioTotal = valorPorHora * horasTrabalhadas;
        
        
        System.out.println("O total do seu salário neste mês é: R$" + salarioTotal);
        
        scanner.close();

        /*Programa simples para calcular quanto a pessoa ganha por mês baseado em quanto ela ganha por hora
        e quantas horas ela trabalhou no mês*/
    }
}