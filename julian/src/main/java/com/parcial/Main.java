package com.parcial;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<FiguraGeometrica> figuras = new ArrayList<>();
        // Dos rectángulos
        figuras.add(FiguraFactory.crearFigura("Rectangulo", 4.0, 5.0));
        figuras.add(FiguraFactory.crearFigura("Rectangulo", 3.0, 2.0));
        // Tres círculos
        figuras.add(FiguraFactory.crearFigura("Circulo", 3.0, 0.0));
        figuras.add(FiguraFactory.crearFigura("Circulo", 4.0, 0.0));
        figuras.add(FiguraFactory.crearFigura("Circulo", 2.0, 0.0));
        // Tres triángulos
        figuras.add(FiguraFactory.crearFigura("Triangulo", 3.0, 4.0));
        figuras.add(FiguraFactory.crearFigura("Triangulo", 5.0, 2.0));
        figuras.add(FiguraFactory.crearFigura("Triangulo", 6.0, 3.0));

        CommandManager manager = new CommandManager();
        manager.registrar("areas", new CalcularAreasCommand(figuras));
        manager.registrar("nombres", new ObtenerNombresCommand(figuras));
        manager.registrar("promedio", new PromedioAreaCommand(figuras));

        Invoker invoker;

        // Ejecutar comando de áreas
        invoker = new Invoker(manager.getCommand("areas"));
        invoker.execute();

        // Ejecutar comando de nombres
        invoker = new Invoker(manager.getCommand("nombres"));
        invoker.execute();

        // Ejecutar comando de promedio de áreas
        invoker = new Invoker(manager.getCommand("promedio"));
        invoker.execute();
    }
}
