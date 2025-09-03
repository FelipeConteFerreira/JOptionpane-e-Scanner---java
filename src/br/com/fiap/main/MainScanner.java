package br.com.fiap.main;

import br.com.fiap.bean.FolhaDePagamento;

import java.util.Scanner;

public class MainScanner {
    public static void main(String[] args) {
        FolhaDePagamento folha = new FolhaDePagamento();
        double salarioBruto, descontoINSS, valorPLanoDeSaude;
        int numeroDeDependentes;
    Scanner scan;
    try {
        scan = new Scanner(System.in);
        // Leitura de informações
        System.out.println("Digite salario bruto: ");
        salarioBruto = scan.nextDouble();
        System.out.print("Digite número de dependentes: ");
        numeroDeDependentes = scan.nextInt();
        System.out.print("Digite desconto INSS: ");
        descontoINSS = scan.nextDouble();
        System.out.print("Digite valor do plano de saúde: ");
        valorPLanoDeSaude = scan.nextDouble();
        // atribuindo os valores ao objeto da classe
        folha.salarioBruto = salarioBruto;
        folha.numeroDeDependentes = numeroDeDependentes;
        folha.descontoINSS = descontoINSS;
        folha.valorPlanoDeSaude = valorPLanoDeSaude;
        // exibindo as informações e resultado
        System.out.printf("Salario Bruto: R$ %.2f" +
                        "\nDependentes: %d" +
                        "\nINSS: %1f%% \nPlano de Saude: R$ %.2f" +
                        "\nSalario Liquido: R$ %.2f",
                folha.salarioBruto, folha.numeroDeDependentes, folha.descontoINSS,
                folha.valorPlanoDeSaude, folha.calcularSalarioLiquido());

    } catch (Exception e) {
        System.out.println("formato incorreto!");
    }
}
}
