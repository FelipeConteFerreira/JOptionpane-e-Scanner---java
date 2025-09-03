package br.com.fiap.main;

import br.com.fiap.bean.FolhaDePagamento;

public class Main {
    public static void main(String[] args){
        FolhaDePagamento folha = new FolhaDePagamento();
        folha.salarioBruto = 10000;
        folha.descontoINSS = 15;
        folha.numeroDeDependentes = 4;
        folha.valorPlanoDeSaude = 150;
        System.out.printf("Salario Bruto: R$ %.2f \nDependentes: %d " +
                "\n INSS: %.1f%% \nPLano de Saude: R$ %.2f \nSalario" +
                "Liquido: R$ %.2f ", folha.salarioBruto, folha.numeroDeDependentes,
                folha.descontoINSS, folha.valorPlanoDeSaude, folha.calcularSalarioLiquido());
    }

}
