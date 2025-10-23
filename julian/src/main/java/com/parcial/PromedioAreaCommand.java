package com.parcial;

import java.util.List;

public class PromedioAreaCommand implements Command{
    private List<FiguraGeometrica> figuras;
    public PromedioAreaCommand(List<FiguraGeometrica> figuras) {
        this.figuras = figuras;
    }
    
    @Override
    public void execute() {
        double suma = 0.0;
        for(FiguraGeometrica f : figuras) {
            suma += f.area();
        }
        double promedio = figuras.isEmpty() ? 0 : suma / figuras.size();
        System.out.println("Promedio del área de figuras: " + promedio);
    }
}
