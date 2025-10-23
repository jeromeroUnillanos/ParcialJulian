package com.parcial;

public class Triangulo extends FiguraGeometrica{
    Double base; 
    Double altura;

    Triangulo (Double base, Double altura) 
    { 
        this.nombre = "Triangulo"; 
        this.base = base; 
        this.altura = altura; 
    }
    
    Double area() 
    { 
        return (base * altura)/2; 
    }

}
