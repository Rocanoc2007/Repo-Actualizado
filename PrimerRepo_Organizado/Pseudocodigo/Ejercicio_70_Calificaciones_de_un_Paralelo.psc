Algoritmo Calificaciones de un Paralelo
Inicio
    // Declaracion de variables
    Definir i, contAprobados, contReprobados como entero
    Definir suma, promedio, notaAlta, notaBaja como real
    Definir posAlta, posBaja como entero
    Dimension aNotas[12] como real
    // Inicializacion de contadores
    contReprobados <- 0,contAprobados <- 0,suma <- 0
    // Ingreso de notas
    Escribir "Ingrese las notas del paralelo"
    Para(i=0;i<=11;i++)hacer
        Hacer
            Leer aNotas[i]
        Hasta (aNotas[i]>=0 y aNotas[i]<=10)

        suma <- suma + aNotas[i]
    FinPara
    // Datos de la matriz
    Para(i=0;i<=11;i++)hacer
        Escribir aNotas[i]
    FinPara
    // Promedio del paralelo
    promedio <- suma/12
    // Inicializacion de nota alta y baja
    notaAlta <- aNotas[0]
    notaBaja <- aNotas[0]
    posAlta <- 0
    posBaja <- 0
    // Procesamiento de notas
    Para(i=0;i<=11;i++)hacer
        // Aprobados y reprobados
        Si(aNotas[i]>=7)entonces
            contAprobados <- contAprobados+1
        SiNo
            contReprobados <- contReprobados+1
        FinSi
        // Nota alta
        Si(aNotas[i]>notaAlta)entonces
            notaAlta <- aNotas[i]
            posAlta <- i
        FinSi
        // Nota baja
        Si(aNotas[i]<notaBaja)entonces
            notaBaja <- aNotas[i]
            posBaja <- i
        FinSi
    FinPara
    // Mostrar resultados
    Escribir "El promedio del paralelo es:",promedio
    Escribir "Los estudiantes aprobados son:",contAprobados
    Escribir "Los estudiantes reprobados son:",contReprobados
    Escribir "La nota mas alta es:",notaAlta
    Escribir "Posicion:",posAlta
    Escribir "La nota mas baja es:",notaBaja
    Escribir "Posicion:",posBaja
    // Clasificacion del promedio
    Si(promedio>=9)entonces
        Escribir "Excelente"
    SiNo
        Si(promedio>=7)entonces
            Escribir "Bueno"
        SiNo
            Si(promedio>=5)entonces
                Escribir "Regular"
            SiNo
                Escribir "Deficiente"
            FinSi
        FinSi
    FinSi
Fin