package com.parcial;

public class Circulo extends FiguraGeometrica{
    Double radio;
    
    Circulo (Double radio) 
    { 
        this.nombre = "Circulo"; 
        this.radio = radio; 
    }

    Double area() 
    { 
        return Math.PI * radio * radio; 
    }
}
