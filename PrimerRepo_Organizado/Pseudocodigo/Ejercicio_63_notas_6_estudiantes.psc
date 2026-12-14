Inicio
    Definir notas[6] como Real
    Definir i como Entero

    // Ingresar y validar las notas
    Para (i = 1; i <= 6; i++) hacer
        hacer
            << "Ingrese la nota del estudiante"
            >> notas[i]

            Si (notas[i] < 0 O notas[i] > 10) entonces
                << "Nota incorrecta. Ingrese nuevamente"
            FinSi

        Hasta Que (notas[i] >= 0 Y notas[i] <= 10)
    FinPara

    // Determinar quiénes aprobaron
    Para (i = 1; i <= 6; i++) hacer
        Si (notas[i] >= 7) entonces
            << "Estudiante", i, notas[i], "Aprobado"
        Sino
            << "Estudiante", i, notas[i], "Reprobado"
        FinSi
    FinPara
Fin