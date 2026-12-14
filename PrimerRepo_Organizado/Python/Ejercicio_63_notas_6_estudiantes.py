notas = []

# Ingresar las notas de los 6 estudiantes
for i in range(6):
    nota = float(input(f"Ingrese la nota del estudiante {i+1}: "))

    # Validar que la nota esté entre 0 y 10
    while nota < 0 or nota > 10:
        print("Nota incorrecta")
        nota = float(input("Ingrese nuevamente la nota: "))

    # Guardar la nota válida en el arreglo
    notas.append(nota)

# Mostrar los estudiantes aprobados y reprobados
for i in range(6):
    if notas[i] >= 7:
        print(f"Estudiante {i+1}: {notas[i]} - Aprobado")
    else:
        print(f"Estudiante {i+1}: {notas[i]} - Reprobado")