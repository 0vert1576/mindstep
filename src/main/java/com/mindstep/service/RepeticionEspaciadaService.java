package com.mindstep.service;

public class RepeticionEspaciadaService {

    public int calcularIntervalo(int aciertosConsecutivos, boolean ultimoCorrecto) {
        if (!ultimoCorrecto) {
            return 1; // Reaparece al día siguiente
        }
        // Algoritmo simplificado tipo Leitner
        if (aciertosConsecutivos <= 1) return 1;
        if (aciertosConsecutivos == 2) return 2;
        if (aciertosConsecutivos == 3) return 4;
        if (aciertosConsecutivos == 4) return 7;
        if (aciertosConsecutivos == 5) return 15;
        return 30;
    }

    public boolean debeRepasar(int intervalo, java.time.LocalDate fechaUltimoIntento) {
        java.time.LocalDate fechaRepaso = fechaUltimoIntento.plusDays(intervalo);
        return !java.time.LocalDate.now().isBefore(fechaRepaso);
    }
}