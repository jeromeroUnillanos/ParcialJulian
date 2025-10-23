package com.parcial;

import java.util.List;

public class ObtenerNombresCommand implements Command{
    private List<FiguraGeometrica> figuras;
    public ObtenerNombresCommand(List<FiguraGeometrica> figuras) {
        this.figuras = figuras;
    }
    @Override
    public void execute() {
        System.out.println("Nombres de las figuras:");
        for(FiguraGeometrica f : figuras) {
            System.out.println(f.getNombre());
        }
    }
}
