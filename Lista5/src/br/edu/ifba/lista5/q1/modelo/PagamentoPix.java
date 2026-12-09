/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifba.lista5.q1.modelo;

/**
 *
 * @author Tarcísio
 */
public class PagamentoPix extends Pagamento {
    // atributos e construtor
    public PagamentoPix(double valorOriginal, String identificador) {
        super(valorOriginal, identificador);
    }

    @Override
    public double calcularValorFinal() {
        return getValorOriginal() * 0.9;
    }
    
    
    
}
