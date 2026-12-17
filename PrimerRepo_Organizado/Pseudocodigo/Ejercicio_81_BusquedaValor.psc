Algoritmo Búsqueda de un valor en el arreglo
Inicio
    // Definición de variables
    i, buscar, cont como entero
    porcentaje como real
    Dimension numeros[12] como entero

    // Inicialización del contador
    cont <- 0

    // Llenado del arreglo
    Para(i=0; i<12; i++)hacer
        Escribir "Ingrese el número", i + 1
        Leer numeros[i]
    FinPara
    // Solicitud del número a buscar
    Escribir "Ingrese el número que desea buscar"
    Leer buscar

    // Contar las repeticiones del número buscado
    Para(i=0; i<12; i++)hacer
        Si(numeros[i] = buscar)entonces
            cont++
        FinSi
    FinPara
    // Mostrar las posiciones donde aparece el número
    Si(cont > 0)entonces
        Escribir "El número se encuentra en las posiciones:"
        Para(i=0; i<12; i++)hacer
            Si(numeros[i] = buscar)entonces
                Escribir i + 1
            FinSi
        FinPara
    SiNo
        Escribir "El número no existe en el arreglo"
    FinSi
    // Cálculo del porcentaje de aparición
    porcentaje <- cont * 100.0 / 12

    // Presentación de resultados
    Escribir "El número aparece un total de:", cont, "veces"
    Escribir "El porcentaje de aparición es:", porcentaje, "%"
Fin