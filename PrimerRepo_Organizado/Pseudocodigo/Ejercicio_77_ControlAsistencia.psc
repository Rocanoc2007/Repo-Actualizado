Algoritmo Control de asistencia semanal
Inicio
    // Definición de variables
    i, total, contPerfecta, contFaltas, mayorAsistencia, menorAsistencia, estudianteMayor, estudianteMenor como entero
    promedio, porcentaje como real
    Dimension asistencias[10] como entero

    // Inicialización de los contadores
    total <- 0
    contPerfecta <- 0
    contFaltas <- 0
    estudianteMayor <- 0
    estudianteMenor <- 0

    // Llenado del arreglo
    Para(i=0; i<10; i++)hacer
        hacer
            Escribir "Ingrese el total de asistencias del estudiante", i + 1
            Leer asistencias[i]
        Hasta (asistencias[i] >= 0 Y asistencias[i] <= 5)
    FinPara
    // Cálculo del total de asistencias
    Para(i=0; i<10; i++)hacer
        total <- total + asistencias[i]
    FinPara
    // Promedio y porcentaje de asistencia del grupo
    promedio <- total / 10.0
    porcentaje <- promedio * 100 / 5

    // Contar asistencias perfectas y más de dos faltas
    Para(i=0; i<10; i++)hacer
        Si(asistencias[i] = 5)entonces
            contPerfecta++
        FinSi
        Si(5 - asistencias[i] > 2)entonces
            contFaltas++
        FinSi
    FinPara
    // Estudiante con mayor y menor asistencia
    mayorAsistencia <- asistencias[0]
    menorAsistencia <- asistencias[0]
    Para(i=0; i<10; i++)hacer
        Si(asistencias[i] > mayorAsistencia)entonces
            mayorAsistencia <- asistencias[i]
            estudianteMayor <- i
        FinSi
        Si(asistencias[i] < menorAsistencia)entonces
            menorAsistencia <- asistencias[i]
            estudianteMenor <- i
        FinSi
    FinPara
    // Presentación de resultados
    Escribir "El promedio de asistencias es:", promedio
    Escribir "El porcentaje de asistencia del grupo es:", porcentaje, "%"
    Escribir "Estudiantes con asistencia perfecta:", contPerfecta
    Escribir "Estudiantes con más de dos faltas:", contFaltas
    Escribir "La mayor asistencia fue:", mayorAsistencia
    Escribir "El estudiante fue:", estudianteMayor + 1
    Escribir "La menor asistencia fue:", menorAsistencia
    Escribir "El estudiante fue:", estudianteMenor + 1

    // Mensaje si el porcentaje es menor al 70 por ciento
    Si(porcentaje < 70)entonces
        Escribir "Se recomienda mejorar la asistencia del grupo"
    FinSi
Fin