package com.mindstep.service;

public class GamificacionService {
    private static final int XP_POR_RESPUESTA = 10;
    private static final int XP_POR_RACHA = 5;

    public int calcularXPGanado(boolean correcta, int racha) {
        if (correcta) {
            return XP_POR_RESPUESTA + (racha * XP_POR_RACHA);
        }
        return 0;
    }

    public int calcularNivel(int xpTotal) {
        return (xpTotal / 100) + 1;
    }
}