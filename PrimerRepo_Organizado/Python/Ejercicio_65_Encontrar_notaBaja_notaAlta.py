nota = []

# Ingresar las notas de los 5 estudiantes
for i in range(5):
    nota.append(float(input(f"Ingrese la nota {i+1}: ")))

# Inicializar la nota alta y baja
notaAlta = nota[0]
notaBaja = nota[0]

# Comparar las notas del arreglo
for i in range(1, 5):
    if nota[i] > notaAlta:
        notaAlta = nota[i]

    if nota[i] < notaBaja:
        notaBaja = nota[i]

# Mostrar los resultados
print("Nota más alta:", notaAlta)
print("Nota más baja:", notaBaja)