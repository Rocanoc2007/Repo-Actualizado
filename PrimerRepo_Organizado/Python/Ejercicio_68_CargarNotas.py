# Crear un arreglo vacío para almacenar las notas
notas = []

# Ingresar las notas de los 5 estudiantes
for i in range(5):
    nota = float(input(f"Ingrese la nota {i + 1}: "))
    notas.append(nota)

# Mostrar las notas ingresadas
print("Las notas ingresadas son:")

# Recorrer el arreglo para mostrar cada nota
for i in range(len(notas)):
    print(f"La nota {i + 1} es: {notas[i]}")