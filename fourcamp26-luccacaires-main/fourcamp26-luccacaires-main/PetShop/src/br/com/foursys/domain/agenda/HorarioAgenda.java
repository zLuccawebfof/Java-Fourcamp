package br.com.foursys.domain.agenda;

import java.time.OffsetDateTime;

public class HorarioAgenda {

    public static boolean hora(OffsetDateTime horario) {

        // Pega somente a hora do horário digitado (ex: 14:30 -> 14)
        int hora = horario.getHour();

        // Pega somente a hora do horário digitado (ex: 14:30 -> 14)
        boolean manha = hora >= 8 && hora < 12;

        // Verifica se está no período da tarde (13:00 até 17:59)
        boolean tarde = hora >= 13 && hora < 18;

        // Retorna true se estiver em qualquer período válido
        // Se não estiver em nenhum → retorna false
        return manha || tarde;
    }
}
