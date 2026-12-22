Inicio
    Dimension aNotas[5][6] Como Real

    // Ingreso de las notas
    << "Ingrese las notas"
    Para(i=0; i<5; i++) Hacer
        Para(j=0; j<6; j++) Hacer
            >> aNotas[i][j]
        FinPara
    FinPara

    // Presentación de la matriz
    Para(i=0; i<5; i++) Hacer
        Para(j=0; j<6; j++) Hacer
            << aNotas[i][j]
        FinPara
    FinPara
Fin