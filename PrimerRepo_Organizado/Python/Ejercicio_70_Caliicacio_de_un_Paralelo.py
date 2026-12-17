# Declaracion de variables
contAprobados = 0
contReprobados = 0
suma = 0
promedio = 0
notaAlta = 0
notaBaja = 0
posAlta = 0
posBaja = 0
aNotas = [0] * 12
# Ingreso de notas
print("Ingrese las notas del paralelo")
for i in range(0, 12):
    while True:
        aNotas[i] = float(input("Ingrese la nota del estudiante " + str(i + 1) + ": "))
        if aNotas[i] >= 0 and aNotas[i] <= 10:
            break
    suma = suma + aNotas[i]
# Mostrar notas
print("\nNotas del paralelo:")
for i in range(0, 12):
    print("Estudiante", i + 1, ":", aNotas[i])
# Promedio del paralelo
promedio = suma / 12
# Inicializacion de nota alta y baja
notaAlta = aNotas[0]
notaBaja = aNotas[0]
posAlta = 0
posBaja = 0
# Procesamiento de notas
for i in range(0, 12):
    # Aprobados y reprobados
    if aNotas[i] >= 7:
        contAprobados = contAprobados + 1
    else:
        contReprobados = contReprobados + 1
    # Nota alta
    if aNotas[i] > notaAlta:
        notaAlta = aNotas[i]
        posAlta = i
    # Nota baja
    if aNotas[i] < notaBaja:
        notaBaja = aNotas[i]
        posBaja = i
# Mostrar resultados
print("\nEl promedio del paralelo es:", promedio)
print("Los estudiantes aprobados son:", contAprobados)
print("Los estudiantes reprobados son:", contReprobados)
print("La nota mas alta es:", notaAlta)
print("Posicion:", posAlta)
print("La nota mas baja es:", notaBaja)
print("Posicion:", posBaja)
# Clasificacion del promedio
if promedio >= 9:
    print("Excelente")
elif promedio >= 7:
    print("Bueno")
elif promedio >= 5:
    print("Regular")
else:
    print("Deficiente")