Inicio
    Definir n, cont, i como Entero
    Definir suma, promedio como Real
    cont <- 0
    suma <- 0

    // Ingresar la cantidad de notas
    << "Ingrese la cantidad de notas"
    >> n

    Definir notas[n] como Real

    // Ingresar y sumar las notas
    Para (i = 1; i <= n; i++) hacer
        << "Ingrese las notas"
        >> notas[i]
        suma <- suma + notas[i]
    FinPara

    // Calcular el promedio del grupo
    promedio <- suma / n

    // Contar las notas superiores al promedio
    Para (i = 1; i <= n; i++) hacer
        Si (notas[i] > promedio) entonces
            cont++
        FinSi
    FinPara

    // Mostrar los resultados
    << "Promedio del grupo: ", promedio
    << "Notas por encima del promedio: ", cont
Fin