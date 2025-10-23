package com.parcial;

import java.util.List;

public class CalcularAreasCommand implements Command {
    private List<FiguraGeometrica> figuras;

    public CalcularAreasCommand(List<FiguraGeometrica> figuras) {
        this.figuras = figuras;
    }
    
    @Override
    public void execute() {
        System.out.println("Áreas de las figuras:");
        for(FiguraGeometrica f : figuras) {
            System.out.println(f.getNombre() + ": " + f.area());
        }
    }
    
}
