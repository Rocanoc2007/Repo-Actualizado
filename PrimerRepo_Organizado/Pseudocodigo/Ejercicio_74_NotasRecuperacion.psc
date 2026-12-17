Algoritmo Calificaciones de un examen con recuperación
Inicio
    // Definición de variables
    i, contRecuperacion, contAprobados como entero
    sumaInicial, sumaFinal, promedioInicial, promedioFinal, notaRecuperacion como real
    Dimension notas[15] como real

    // Inicialización de los contadores
    sumaInicial <- 0
    sumaFinal <- 0
    contRecuperacion <- 0
    contAprobados <- 0

    // Llenado del arreglo
    Para(i=0; i<15; i++)hacer
        hacer
            Escribir "Ingrese la nota del estudiante", i + 1
            Leer notas[i]
        Hasta (notas[i] >= 0 Y notas[i] <= 10)
    FinPara
    // Cálculo del promedio inicial
    Para(i=0; i<15; i++)hacer
        sumaInicial <- sumaInicial + notas[i]
    FinPara
    promedioInicial <- sumaInicial / 15.0

    // Identificar y contar estudiantes que deben recuperación
    Escribir "Estudiantes que deben recuperación:"
    Para(i=0; i<15; i++)hacer
        Si(notas[i] < 7)entonces
            contRecuperacion++
            Escribir "Estudiante", i + 1, "Nota:", notas[i]
        FinSi
    FinPara
    Si(contRecuperacion = 0)entonces
        Escribir "Ningún estudiante debe recuperación"
    FinSi
    // Ingreso de las notas de recuperación
    Para(i=0; i<15; i++)hacer
        Si(notas[i] < 7)entonces
            hacer
                Escribir "Ingrese la nota de recuperación del estudiante", i + 1
                Leer notaRecuperacion
            Hasta (notaRecuperacion >= 0 Y notaRecuperacion <= 10)
            // Reemplazar la nota solo si es mayor
            Si(notaRecuperacion > notas[i])entonces
                notas[i] <- notaRecuperacion
            FinSi
        FinSi
    FinPara
    // Cálculo del promedio final
    Para(i=0; i<15; i++)hacer
        sumaFinal <- sumaFinal + notas[i]
    FinPara
    promedioFinal <- sumaFinal / 15.0

    // Contar estudiantes aprobados después de la recuperación
    Para(i=0; i<15; i++)hacer
        Si(notas[i] >= 7)entonces
            contAprobados++
        FinSi
    FinPara
    // Presentación de resultados
    Escribir "El promedio inicial es:", promedioInicial
    Escribir "Estudiantes que deben recuperación:", contRecuperacion
    Escribir "El promedio final es:", promedioFinal
    Escribir "Estudiantes aprobados después de la recuperación:", contAprobados
Fin