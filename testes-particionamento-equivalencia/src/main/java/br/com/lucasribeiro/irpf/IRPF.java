package br.com.lucasribeiro.irpf;

public class IRPF {
    
    public double calcular(double salario) {
        if (salario < 0) {
            throw new IllegalArgumentException("Valor inválido: salário não pode ser negativo");
        }
        if (salario <= 1903.98) {
            return 0.00;
        }
        if (salario <= 2826.65) {
            return (salario * 0.075) - 142.80;
        }
        if (salario <= 3751.05) {
            return (salario * 0.15) - 354.80;
        }
        if (salario <= 4664.68) {
            return (salario * 0.225) - 636.13;
        }
        return (salario * 0.275) - 869.36;
    }
}
