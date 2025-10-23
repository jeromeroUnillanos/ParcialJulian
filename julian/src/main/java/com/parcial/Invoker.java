package com.parcial;

public class Invoker {
    private Command comando;
    public Invoker (Command comando) 
    { 
        this.comando = comando; 
    }

    public void execute() 
    { 
        comando.execute(); 
    }
}
