package com.parcial;

public class FiguraFactory {
    public static FiguraGeometrica crearFigura(String tipo, Double datos,Double datos2) {
        switch(tipo) {
            case "Rectangulo": return new Rectangulo(datos, datos2);
            case "Circulo": return new Circulo(datos);
            case "Triangulo": return new Triangulo(datos, datos2);
            default: throw new IllegalArgumentException("Tipo no soportado");
        }
    }
}
