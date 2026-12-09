/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifba.lista5.q1.modelo;

/**
 *
 * @author Tarcísio
 */
public class PagamentoCartaoCredito extends Pagamento {
    // Atributos e construtor
    private int parcelas;

    public PagamentoCartaoCredito(double valorOriginal, String identificador, int parcelas) {
        super(valorOriginal, identificador);
        
        setParcelas(parcelas);
    }

    public int getParcelas() {
        return parcelas;
    }

    public void setParcelas(int parcelas) {
        if ( parcelas < 1 ) {
            throw new IllegalArgumentException("Parcelas inválidas.");
        }
        this.parcelas = parcelas;
    }
    
    // métodos
    @Override
    public double calcularValorFinal() {
        if (parcelas > 3) {
            return getValorOriginal() * 1.05;
        }
        return getValorOriginal();
    }
    
}
