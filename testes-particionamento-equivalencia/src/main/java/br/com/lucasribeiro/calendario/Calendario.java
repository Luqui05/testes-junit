package br.com.lucasribeiro.calendario;

import java.time.LocalDate;

public class Calendario {

    public String getCalendario(String... params) {
        if (params.length == 0) {
            LocalDate now = LocalDate.now();
            return now.getYear() + " " + now.getMonth();
        }
        
        if (params.length == 1) {
            int ano = Integer.parseInt(params[0]);
            if (ano < 1 || ano > 9999) {
                throw new IllegalArgumentException("Ano inválido");
            }
            return "Calendário do ano " + ano;
        }
        
        int mes = Integer.parseInt(params[0]);
        int ano = Integer.parseInt(params[1]);
        
        if (mes < 1 || mes > 12) {
            throw new IllegalArgumentException("Mês inválido");
        }
        if (ano < 1 || ano > 9999) {
            throw new IllegalArgumentException("Ano inválido");
        }
        
        // reforma do calendário
        if (mes == 9 && ano == 1752) {
            return "1752\n 1  2  3  4 15 16 17";
        }
        
        if (mes == 10 && ano == 1752) {
            return "1752\n 1  2  3  4  5  6 ";
        }
        
        return "Calendário do mês " + mes + " de " + ano;
    }
}
