/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifba.lista5.q1.modelo;

/**
 *
 * @author Tarcísio
 */
public abstract class Pagamento {
    // atributos e construtor
    private double valorOriginal;
    private String identificador;

    public Pagamento(double valorOriginal, String identificador) {
        setValorOriginal(valorOriginal);
        setIdentificador(identificador);
    }
    
    // getters e setters
    public double getValorOriginal() {
        return valorOriginal;
    }

    public void setValorOriginal(double valorOriginal) {
        if (valorOriginal <= 0) {
            throw new IllegalArgumentException("Valor nulo ou negativo.");
        }
        this.valorOriginal = valorOriginal;
    }

    public String getIdentificador() {
        return identificador;
    }

    public void setIdentificador(String identificador) {
        if (identificador.trim().length() < 1 || identificador == null) {
            throw new IllegalArgumentException("Identificador inválido.");
        }
        this.identificador = identificador;
    }
    
    // métodos
    
    public void exibirRecibo() {
        System.out.println("Id: " + identificador);
        System.out.println("Valor: " + valorOriginal);
        System.out.println("Valor final: " + calcularValorFinal());
    }
    
    public abstract double calcularValorFinal();
}
