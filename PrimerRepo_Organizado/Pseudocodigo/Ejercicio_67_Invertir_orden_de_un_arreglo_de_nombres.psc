Inicio
    Definir n, i como Entero
    Definir aux como Cadena

    // Ingresar la cantidad de estudiantes
    << "Ingrese la cantidad de estudiantes"
    >> n

    Definir nombres[n] como Cadena

    // Ingresar los nombres
    Para (i = 1; i <= n; i++) hacer
        << "Ingrese el nombre del estudiante"
        >> nombres[i]
    FinPara

    // Invertir el orden del arreglo
    Para (i = 1; i <= Trunc(n/2); i++) hacer
        aux <- nombres[i]
        nombres[i] <- nombres[n-i+1]
        nombres[n-i+1] <- aux
    FinPara

    // Mostrar el arreglo invertido
    << "Nombres en orden invertido"

    Para (i = 1; i <= n; i++) hacer
        << nombres[i]
    FinPara
Fin