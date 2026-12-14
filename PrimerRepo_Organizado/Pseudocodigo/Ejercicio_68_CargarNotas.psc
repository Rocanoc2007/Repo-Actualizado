Inicio
    Definir notas[5] como Real
    Definir i como Entero

    // Ingresar las notas de los 5 estudiantes
    Para (i = 1; i <= 5; i++) hacer
        << "Ingrese la nota ", i
        >> notas[i]
    FinPara

    // Mostrar las notas almacenadas en el arreglo
    << "Las notas ingresadas son:"

    Para (i = 1; i <= 5; i++) hacer
        << "La nota ", i, " es: ", notas[i]
    FinPara
Fin