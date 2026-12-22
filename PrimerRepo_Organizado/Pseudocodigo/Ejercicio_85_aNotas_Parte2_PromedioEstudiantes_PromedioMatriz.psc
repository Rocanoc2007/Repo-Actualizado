Inicio
    Dimension aNotas[5][6] Como Real
    Definir suma1, suma2, suma3, suma4, suma5, SM Como Real
    Definir prom1, prom2, prom3, prom4, prom5, PM Como Real

    // Inicialización de acumuladores
    suma1 <- 0
    suma2 <- 0
    suma3 <- 0
    suma4 <- 0
    suma5 <- 0
    SM <- 0

    // Ingreso de las notas
    << "Ingrese las notas"
    Para(i=0; i<5; i++) Hacer
        Para(j=0; j<6; j++) Hacer
            >> aNotas[i][j]

            // Suma de notas del estudiante 1
            Si(i=0) Entonces
                suma1 <- suma1 + aNotas[i][j]
            FinSi

            // Suma de notas del estudiante 2
            Si(i=1) Entonces
                suma2 <- suma2 + aNotas[i][j]
            FinSi

            // Suma de notas del estudiante 3
            Si(i=2) Entonces
                suma3 <- suma3 + aNotas[i][j]
            FinSi

            // Suma de notas del estudiante 4
            Si(i=3) Entonces
                suma4 <- suma4 + aNotas[i][j]
            FinSi

            // Suma de notas del estudiante 5
            Si(i=4) Entonces
                suma5 <- suma5 + aNotas[i][j]
            FinSi

            // Suma de todas las notas de la matriz
            SM <- SM + aNotas[i][j]
        FinPara
    FinPara

    // Cálculo del promedio de cada estudiante
    prom1 <- suma1 / 6
    prom2 <- suma2 / 6
    prom3 <- suma3 / 6
    prom4 <- suma4 / 6
    prom5 <- suma5 / 6

    // Cálculo del promedio de toda la clase
    PM <- SM / 30

    // Presentación de resultados
    << prom1
    << prom2
    << prom3
    << prom4
    << prom5
    << PM
Fin