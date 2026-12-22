Inicio
    Dimension aNotas[5][6] Como Real
    Definir suma, promedio Como Real

    // Ingreso de las notas
    << "Ingrese las notas"
    Para(i=0; i<5; i++) Hacer
        Para(j=0; j<6; j++) Hacer
            >> aNotas[i][j]
        FinPara
    FinPara

    // Recorrido por columnas
    Para(j=0; j<6; j++) Hacer

        // Reiniciar el acumulador para cada actividad
        suma <- 0

        // Suma de las notas de cada actividad
        Para(i=0; i<5; i++) Hacer
            suma <- suma + aNotas[i][j]
        FinPara

        // Cálculo del promedio de la actividad
        promedio <- suma / 5

        // Presentación del resultado
        << promedio
    FinPara
Fin