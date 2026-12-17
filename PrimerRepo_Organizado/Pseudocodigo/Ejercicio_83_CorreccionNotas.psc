Algoritmo Validación y corrección de datos
Inicio
    // Definición de variables
    i, contInvalidas, contCorrecciones como entero
    total, promedio como real
    Dimension notas[10] como real

    // Inicialización de los contadores
    total <- 0
    contInvalidas <- 0
    contCorrecciones <- 0

    // Llenado del arreglo sin validación inicial
    Para(i=0; i<10; i++)hacer
        Escribir "Ingrese la nota del estudiante", i + 1
        Leer notas[i]
    FinPara
    // Contar las notas inválidas
    Para(i=0; i<10; i++)hacer
        Si(notas[i] < 0 O notas[i] > 10)entonces
            contInvalidas++
        FinSi
    FinPara
    // Corrección únicamente de las notas inválidas
    Para(i=0; i<10; i++)hacer
        Mientras (notas[i] < 0 O notas[i] > 10)hacer
            Escribir "Corrija la nota del estudiante", i + 1
            Leer notas[i]
            contCorrecciones++
        FinMientras
    FinPara
    // Cálculo del promedio final
    Para(i=0; i<10; i++)hacer
        total <- total + notas[i]
    FinPara
    promedio <- total / 10.0

    // Presentación del arreglo corregido
    Escribir "Notas después de la corrección:"
    Para(i=0; i<10; i++)hacer
        Escribir notas[i]
    FinPara
    // Presentación de resultados
    Escribir "Notas inicialmente inválidas:", contInvalidas
    Escribir "Total de ingresos de corrección:", contCorrecciones
    Escribir "El promedio final es:", promedio
Fin