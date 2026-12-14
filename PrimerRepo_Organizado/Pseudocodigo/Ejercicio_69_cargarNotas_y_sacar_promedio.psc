Inicio
    Definir notas[5] como Real
    Definir suma, promedio como Real
    Definir i como Entero

    // Inicializar la variable acumuladora
    suma <- 0

    // Ingresar y acumular las notas
    Para (i = 1; i <= 5; i++) hacer
        << "Ingrese la nota ", i
        >> notas[i]
        suma <- suma + notas[i]
    FinPara

    // Mostrar las notas ingresadas
    << "Las notas ingresadas son:"

    Para (i = 1; i <= 5; i++) hacer
        << "La nota ", i, " es: ", notas[i]
    FinPara

    // Calcular el promedio de las notas
    promedio <- suma / 5

    // Mostrar la suma y el promedio
    << "La suma de las notas es: ", suma
    << "El promedio de las notas es: ", promedio
Fin