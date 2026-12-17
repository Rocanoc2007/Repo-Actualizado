Algoritmo Promedio móvil de temperaturas
Inicio
    // Definición de variables
    i, cont, diaMayor como entero
    total, promedioGeneral, mayorPromedio como real
    Dimension temperaturas[9] como real
    Dimension promedios[7] como real

    // Inicialización de los contadores
    total <- 0
    cont <- 0
    diaMayor <- 0

    // Llenado del arreglo de temperaturas
    Para(i=0; i<9; i++)hacer
        Escribir "Ingrese la temperatura del día", i + 1
        Leer temperaturas[i]
    FinPara
    // Cálculo de los promedios móviles de tres días
    Para(i=0; i<7; i++)hacer
        promedios[i] <- (temperaturas[i] + temperaturas[i + 1] + temperaturas[i + 2]) / 3.0
    FinPara
    // Presentación de los promedios móviles
    Para(i=0; i<7; i++)hacer
        Escribir "Promedio de los días", i + 1, i + 2, i + 3, ":", promedios[i]
    FinPara
    // Identificar el promedio móvil más alto
    mayorPromedio <- promedios[0]
    Para(i=0; i<7; i++)hacer
        Si(promedios[i] > mayorPromedio)entonces
            mayorPromedio <- promedios[i]
            diaMayor <- i
        FinSi
    FinPara
    // Cálculo del promedio general
    Para(i=0; i<9; i++)hacer
        total <- total + temperaturas[i]
    FinPara
    promedioGeneral <- total / 9.0

    // Contar promedios móviles que superaron el promedio general
    Para(i=0; i<7; i++)hacer
        Si(promedios[i] > promedioGeneral)entonces
            cont++
        FinSi
    FinPara
    // Presentación de resultados
    Escribir "El promedio móvil más alto es:", mayorPromedio
    Escribir "Corresponde a los días:", diaMayor + 1, diaMayor + 2, diaMayor + 3
    Escribir "El promedio general es:", promedioGeneral
    Escribir "Promedios móviles que superaron el promedio general:", cont
Fin