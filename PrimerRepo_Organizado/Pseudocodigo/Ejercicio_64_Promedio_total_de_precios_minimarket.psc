Inicio
    Definir n, i como Entero
    Definir suma, promedio como Real
    suma <- 0

    // Ingresar la cantidad de productos
    << "Ingrese la cantidad de productos"
    >> n

    Definir precios[n] como Real

    // Ingresar y sumar los precios
    Para (i = 1; i <= n; i++) hacer
        << "Ingrese el precio del producto"
        >> precios[i]
        suma <- suma + precios[i]
    FinPara

    // Calcular el promedio de los precios
    promedio <- suma / n

    // Mostrar los resultados
    << "Precio total: ", suma
    << "Promedio de precios: ", promedio
Fin