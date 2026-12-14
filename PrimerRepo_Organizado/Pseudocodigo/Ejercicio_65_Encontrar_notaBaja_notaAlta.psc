Inicio
    Definir nota[5] como Real
    Definir notaBaja, notaAlta como Real
    Definir i como Entero

    // Ingresar las notas de los estudiantes
    Para (i = 1; i <= 5; i++) hacer
        << "Ingrese las notas"
        >> nota[i]
    FinPara

    // Inicializar la nota alta y baja
    notaAlta <- nota[1]
    notaBaja <- nota[1]

    // Comparar las notas del arreglo
    Para (i = 2; i <= 5; i++) hacer
        Si (nota[i] > notaAlta) entonces
            notaAlta <- nota[i]
        FinSi

        Si (nota[i] < notaBaja) entonces
            notaBaja <- nota[i]
        FinSi
    FinPara

    // Mostrar los resultados
    << "Nota más alta: ", notaAlta
    << "Nota más baja: ", notaBaja
Fin