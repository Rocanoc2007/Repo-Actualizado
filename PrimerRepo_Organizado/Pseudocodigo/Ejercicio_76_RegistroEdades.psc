Algoritmo Registro de edades de un grupo
Inicio
    // Definición de variables
    i, total, contMenores, contMedios, contMayores, moda, mayorFrecuencia como entero
    promedio como real
    Dimension edades[20] como entero
    Dimension frecuencias[26] como entero

    // Inicialización de los contadores
    total <- 0
    contMenores <- 0
    contMedios <- 0
    contMayores <- 0

    // Llenado del arreglo de frecuencias con ceros
    Para(i=0; i<26; i++)hacer
        frecuencias[i] <- 0
    FinPara
    // Llenado del arreglo de edades
    Para(i=0; i<20; i++)hacer
        hacer
            Escribir "Ingrese la edad del estudiante", i + 1
            Leer edades[i]
        Hasta (edades[i] >= 15 Y edades[i] <= 40)
    FinPara
    // Cálculo de la edad promedio
    Para(i=0; i<20; i++)hacer
        total <- total + edades[i]
    FinPara
    promedio <- total / 20.0

    // Contar estudiantes por rangos de edad
    Para(i=0; i<20; i++)hacer
        Si(edades[i] < 18)entonces
            contMenores++
        SiNo
            Si(edades[i] <= 25)entonces
                contMedios++
            SiNo
                contMayores++
            FinSi
        FinSi
    FinPara
    // Contar las repeticiones de cada edad
    // La edad 15 ocupa la posición 0 y la edad 40 la posición 25
    Para(i=0; i<20; i++)hacer
        frecuencias[edades[i] - 15]++
    FinPara
    // Buscar la edad que más se repite
    mayorFrecuencia <- frecuencias[0]
    moda <- 15
    Para(i=0; i<26; i++)hacer
        Si(frecuencias[i] > mayorFrecuencia)entonces
            mayorFrecuencia <- frecuencias[i]
            moda <- i + 15
        FinSi
    FinPara
    // Presentación de resultados
    Escribir "La edad promedio es:", promedio
    Escribir "Menores de 18 años:", contMenores
    Escribir "Entre 18 y 25 años:", contMedios
    Escribir "Mayores de 25 años:", contMayores
    Escribir "La edad que más se repite es:", moda
    Escribir "Número de repeticiones:", mayorFrecuencia
Fin