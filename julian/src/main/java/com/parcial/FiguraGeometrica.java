package com.parcial;

public abstract class FiguraGeometrica {
    String nombre;
    abstract Double area();

    String getNombre() 
    {
        return nombre; 
    }
}
