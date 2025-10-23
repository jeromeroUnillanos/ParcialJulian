package com.parcial;

import java.util.HashMap;
import java.util.Map;

public class CommandManager {
    private Map<String, Command> comandos = new HashMap<>();
    public void registrar(String key, Command cmd) {
        comandos.put(key, cmd);
    }
    public Command getCommand(String key) {
        return comandos.get(key);
    }
}
