Algoritmo Ordenar y analizar notas
Inicio
    // Definición de variables
    i, j como entero
    aux, mediana, menorNota, mayorNota, diferencia como real
    Dimension notas[8] como real

    // Llenado del arreglo
    Para(i=0; i<8; i++)hacer
        hacer
            Escribir "Ingrese la nota del estudiante", i + 1
            Leer notas[i]
        Hasta (notas[i] >= 0 Y notas[i] <= 10)
    FinPara
    // Ordenar las notas de menor a mayor mediante burbuja
    Para(i=0; i<7; i++)hacer
        Para(j=0; j<7 - i; j++)hacer
            Si(notas[j] > notas[j + 1])entonces
                aux <- notas[j]
                notas[j] <- notas[j + 1]
                notas[j + 1] <- aux
            FinSi
        FinPara
    FinPara
    // Presentación del arreglo ordenado
    Escribir "Notas ordenadas de menor a mayor:"
    Para(i=0; i<8; i++)hacer
        Escribir notas[i]
    FinPara
    // Cálculo de la mediana
    mediana <- (notas[3] + notas[4]) / 2.0

    // Nota mínima, máxima y diferencia
    menorNota <- notas[0]
    mayorNota <- notas[7]
    diferencia <- mayorNota - menorNota

    // Presentación de resultados
    Escribir "La mediana es:", mediana
    Escribir "La nota más baja es:", menorNota
    Escribir "La nota más alta es:", mayorNota
    Escribir "La diferencia entre las notas es:", diferencia
Fin