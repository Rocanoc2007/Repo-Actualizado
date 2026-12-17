Algoritmo Precios de productos con descuento
Inicio
    // Definición de variables
    i, cont como entero
    totalOriginal, totalFinal, ahorro como real
    Dimension precios[7] como real
    Dimension preciosFinales[7] como real

    // Inicialización de los contadores
    totalOriginal <- 0
    totalFinal <- 0
    cont <- 0

    // Llenado del arreglo de precios originales
    Para(i=0; i<7; i++)hacer
        hacer
            Escribir "Ingrese el precio del producto", i + 1
            Leer precios[i]
        Hasta (precios[i] >= 0)
    FinPara
    // Llenado del arreglo de precios finales
    Para(i=0; i<7; i++)hacer
        Si(precios[i] > 15)entonces
            preciosFinales[i] <- precios[i] - precios[i] * 0.1
        SiNo
            preciosFinales[i] <- precios[i]
        FinSi
    FinPara
    // Cálculo del total original
    Para(i=0; i<7; i++)hacer
        totalOriginal <- totalOriginal + precios[i]
    FinPara
    // Cálculo del total con descuentos
    Para(i=0; i<7; i++)hacer
        totalFinal <- totalFinal + preciosFinales[i]
    FinPara
    // Contar los productos que recibieron descuento
    Para(i=0; i<7; i++)hacer
        Si(precios[i] > 15)entonces
            cont++
        FinSi
    FinPara
    // Cálculo del ahorro total
    ahorro <- totalOriginal - totalFinal

    // Presentación de los precios originales y finales
    Para(i=0; i<7; i++)hacer
        Escribir "Producto", i + 1, "Precio original:", precios[i], "Precio final:", preciosFinales[i]
    FinPara
    // Presentación de resultados
    Escribir "El total original es:", totalOriginal
    Escribir "El total con descuentos es:", totalFinal
    Escribir "Productos que recibieron descuento:", cont
    Escribir "El ahorro total es:", ahorro
Fin