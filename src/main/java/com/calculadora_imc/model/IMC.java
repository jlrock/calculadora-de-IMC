package com.calculadora_imc.model;

public class IMC {
    private double peso;
    private double altura;

    public IMC(double peso, double altura){
        this.peso=peso;
        this.altura=altura;
    }

    public double calcularIMC(){
        return peso/(altura*altura);
    }

    public String getCategoria(){
        double imc = calcularIMC();

        if(imc < 16){
            return "Baixo peso (grau I)";
        }
        else if(imc >= 16 && imc <=16.99){
            return "Baixo peso (grau II)";
        }
        else if(imc >= 17 && imc <= 18.49){
            return "Baixo peso (grau III)";
        }
        else if(imc >= 18.50 && imc <= 24.99){
            return "Peso adequado";
        }
        else if(imc >= 25 && imc <= 29.99){
            return "Sobrepeso";
        }
        else if(imc >= 30 && imc <= 34.99){
            return "Obesidade (grau I)";
        }
        else if(imc >= 35 && imc <= 39.99){
            return "Obesidade (grau II)";
        }
        else{
            return "Obesidade (grau III)";
        }
    }

    public double getPeso(){
        return peso;
    }

    public double getAltura(){
        return altura;
    }
}
