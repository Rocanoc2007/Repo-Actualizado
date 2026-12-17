Algoritmo Análisis de ventas diarias
Inicio
    // Definición de variables
    i, cont, diaMayor, diaMenor como entero
    total, promedio, mayorVenta, menorVenta, porcentaje como real
    Dimension ventas[6] como real

    // Inicialización de los contadores
    total <- 0
    cont <- 0
    diaMayor <- 0
    diaMenor <- 0

    // Llenado del arreglo
    Para(i=0; i<6; i++)hacer
        hacer
            Escribir "Ingrese la venta del día", i + 1
            Leer ventas[i]
        Hasta (ventas[i] >= 0)
    FinPara
    // Cálculo del total de ventas
    Para(i=0; i<6; i++)hacer
        total <- total + ventas[i]
    FinPara
    // Promedio de ventas
    promedio <- total / 6.0

    // Día de mayor y menor venta
    mayorVenta <- ventas[0]
    menorVenta <- ventas[0]
    Para(i=0; i<6; i++)hacer
        Si(ventas[i] > mayorVenta)entonces
            mayorVenta <- ventas[i]
            diaMayor <- i
        FinSi
        Si(ventas[i] < menorVenta)entonces
            menorVenta <- ventas[i]
            diaMenor <- i
        FinSi
    FinPara
    // Contar los días que superaron los 100 dólares
    Para(i=0; i<6; i++)hacer
        Si(ventas[i] > 100)entonces
            cont++
        FinSi
    FinPara
    // Porcentaje de días que superaron la meta
    porcentaje <- cont * 100.0 / 6

    // Presentación de resultados
    Escribir "El total de ventas es:", total
    Escribir "El promedio diario es:", promedio
    Escribir "La mayor venta fue de:", mayorVenta
    Escribir "El día fue:", diaMayor + 1
    Escribir "La menor venta fue de:", menorVenta
    Escribir "El día fue:", diaMenor + 1
    Escribir "Días que superaron los 100 dólares:", cont
    Escribir "El porcentaje de días que superaron la meta es:", porcentaje, "%"
Fin