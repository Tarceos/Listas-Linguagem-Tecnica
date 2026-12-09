/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package br.edu.ifba.lista5.q1.aplicacao;

import br.edu.ifba.lista5.q1.modelo.Pagamento;
import br.edu.ifba.lista5.q1.modelo.PagamentoCartaoCredito;
import br.edu.ifba.lista5.q1.modelo.PagamentoPix;
import java.util.ArrayList;

/**
 *
 * @author Tarcísio
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        try {
            ArrayList<Pagamento> p = new ArrayList<>();
            
            p.add(new PagamentoPix(7000, "001"));
            p.add(new PagamentoCartaoCredito(1000, "002", 1));
            p.add(new PagamentoCartaoCredito(3000, "003", 5));
            
            for (Pagamento pag: p) {
                pag.exibirRecibo();
            }
            
            
        } catch (IllegalArgumentException e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }
    
}
