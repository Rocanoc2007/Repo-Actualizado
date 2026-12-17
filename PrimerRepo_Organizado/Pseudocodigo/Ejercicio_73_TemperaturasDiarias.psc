Algoritmo Temperaturas diarias de Loja
Inicio
    // Definición de variables
    i, cont, diaMayor, diaMenor como entero
    total, promedio, mayorTemp, menorTemp como real
    Dimension temperaturas[10] como real

    // Inicialización de los contadores
    total <- 0
    cont <- 0
    diaMayor <- 0
    diaMenor <- 0

    // Llenado del arreglo
    Para(i=0; i<10; i++)hacer
        Escribir "Ingrese la temperatura del día", i + 1
        Leer temperaturas[i]
    FinPara
    // Suma de las temperaturas
    Para(i=0; i<10; i++)hacer
        total <- total + temperaturas[i]
    FinPara
    // Promedio de temperaturas
    promedio <- total / 10.0

    // Día con mayor y menor temperatura
    mayorTemp <- temperaturas[0]
    menorTemp <- temperaturas[0]
    Para(i=0; i<10; i++)hacer
        Si(temperaturas[i] > mayorTemp)entonces
            mayorTemp <- temperaturas[i]
            diaMayor <- i
        FinSi
        Si(temperaturas[i] < menorTemp)entonces
            menorTemp <- temperaturas[i]
            diaMenor <- i
        FinSi
    FinPara
    // Contar los días que superaron los 25 grados
    Para(i=0; i<10; i++)hacer
        Si(temperaturas[i] > 25)entonces
            cont++
        FinSi
    FinPara
    // Presentación de resultados
    Escribir "La temperatura promedio es:", promedio
    Escribir "La temperatura más alta es:", mayorTemp
    Escribir "El día fue:", diaMayor + 1
    Escribir "La temperatura más baja es:", menorTemp
    Escribir "El día fue:", diaMenor + 1
    Escribir "Días con temperatura superior a 25 grados:", cont

    // Clasificación del clima
    Si(promedio > 25)entonces
        Escribir "Clima caluroso"
    SiNo
        Si(promedio >= 20)entonces
            Escribir "Clima templado"
        SiNo
            Escribir "Clima fresco"
        FinSi
    FinSi
Fin