Algoritmo Números primos en un arreglo
Inicio
    // Definición de variables
    i, j, cont, suma como entero
    Dimension numeros[10] como entero
    Dimension primos[10] como entero

    // Inicialización de los contadores
    cont <- 0
    suma <- 0

    // Llenado del arreglo
    Para(i=0; i<10; i++)hacer
        hacer
            Escribir "Ingrese el número", i + 1
            Leer numeros[i]
        Hasta (numeros[i] > 0)
    FinPara
    // Determinar cuáles números son primos
    // Se guarda 1 si es primo y 0 si no es primo
    Para(i=0; i<10; i++)hacer
        primos[i] <- 0
        Si(numeros[i] > 1)entonces
            primos[i] <- 1
            Para(j=2; j<numeros[i]; j++)hacer
                Si(numeros[i] MOD j = 0)entonces
                    primos[i] <- 0
                    Salir
                FinSi
            FinPara
        FinSi
    FinPara
    // Contar y sumar los números primos
    Para(i=0; i<10; i++)hacer
        Si(primos[i] = 1)entonces
            cont++
            suma <- suma + numeros[i]
        FinSi
    FinPara
    // Mostrar los números primos y sus posiciones
    Escribir "Números primos encontrados:"
    Para(i=0; i<10; i++)hacer
        Si(primos[i] = 1)entonces
            Escribir "Número:", numeros[i], "Posición:", i + 1
        FinSi
    FinPara
    Si(cont = 0)entonces
        Escribir "No se encontraron números primos"
    FinSi
    // Presentación de resultados
    Escribir "Cantidad de números primos:", cont
    Escribir "La suma de los números primos es:", suma

    // Determinar si la mayoría son primos
    Si(cont > 5)entonces
        Escribir "La mayoría de los números son primos"
    SiNo
        Escribir "No hay mayoría de números primos"
    FinSi
Fin