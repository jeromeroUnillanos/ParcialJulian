package com.parcial;

public class Rectangulo extends FiguraGeometrica{
    private Double base;
    private Double altura;
    Rectangulo (double base, double altura) 
    { 
        this.nombre = "Rectangulo"; 
        this.base = base; 
        this.altura = altura; 
    }
    Double area() 
    { 
        return base * altura; 
    }
}
