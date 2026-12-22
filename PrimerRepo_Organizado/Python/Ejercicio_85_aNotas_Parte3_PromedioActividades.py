# Matriz de 5 estudiantes y 6 actividades.
aNotas = [[0.0 for j in range(6)] for i in range(5)]

# Ingreso de las notas.
print("Ingrese las notas:")
for i in range(5):
    for j in range(6):
        aNotas[i][j] = float(input(f"Estudiante {i+1}, actividad {j+1}: "))

# Recorrer primero las columnas (actividades).
for j in range(6):
    suma = 0

    # Sumar las notas de los cinco estudiantes.
    for i in range(5):
        suma = suma + aNotas[i][j]

    # Calcular y mostrar el promedio de la actividad.
    promedio = suma / 5
    print(f"Promedio actividad {j+1}: {promedio}")