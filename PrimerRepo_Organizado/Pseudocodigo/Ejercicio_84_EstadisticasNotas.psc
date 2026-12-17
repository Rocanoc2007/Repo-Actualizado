Algoritmo Estadísticas completas de un grupo
Inicio
    // Definición de variables
    i, aprobados, reprobados como entero
    total, promedio, mayorNota, menorNota, rango, porcentaje como real
    Dimension notas[10] como real

    // Inicialización de los contadores
    total <- 0
    aprobados <- 0
    reprobados <- 0

    // Llenado del arreglo
    Para(i=0; i<10; i++)hacer
        hacer
            Escribir "Ingrese la nota del estudiante", i + 1
            Leer notas[i]
        Hasta (notas[i] >= 0 Y notas[i] <= 10)
    FinPara
    // Cálculo del promedio
    Para(i=0; i<10; i++)hacer
        total <- total + notas[i]
    FinPara
    promedio <- total / 10.0

    // Identificar la nota máxima y mínima
    mayorNota <- notas[0]
    menorNota <- notas[0]
    Para(i=0; i<10; i++)hacer
        Si(notas[i] > mayorNota)entonces
            mayorNota <- notas[i]
        FinSi
        Si(notas[i] < menorNota)entonces
            menorNota <- notas[i]
        FinSi
    FinPara
    // Cálculo del rango de notas
    rango <- mayorNota - menorNota

    // Contar estudiantes aprobados y reprobados
    Para(i=0; i<10; i++)hacer
        Si(notas[i] >= 7)entonces
            aprobados++
        SiNo
            reprobados++
        FinSi
    FinPara
    // Porcentaje de aprobación
    porcentaje <- aprobados * 100.0 / 10

    // Presentación de resultados
    Escribir "El promedio es:", promedio
    Escribir "La nota máxima es:", mayorNota
    Escribir "La nota mínima es:", menorNota
    Escribir "El rango de notas es:", rango
    Escribir "Estudiantes aprobados:", aprobados
    Escribir "Estudiantes reprobados:", reprobados
    Escribir "El porcentaje de aprobación es:", porcentaje, "%"

    // Clasificación del rendimiento
    Si(porcentaje > 80)entonces
        Escribir "Rendimiento alto"
    SiNo
        Si(porcentaje >= 50)entonces
            Escribir "Rendimiento medio"
        SiNo
            Escribir "Rendimiento bajo"
        FinSi
    FinSi
Fin