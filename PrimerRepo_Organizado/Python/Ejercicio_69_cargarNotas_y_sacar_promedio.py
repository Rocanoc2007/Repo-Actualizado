# Crear un arreglo vacío para almacenar las notas
notas = []

# Inicializar la variable acumuladora
suma = 0

# Ingresar y acumular las notas
for i in range(5):
    nota = float(input(f"Ingrese la nota {i + 1}: "))
    notas.append(nota)
    suma = suma + notas[i]

# Mostrar las notas ingresadas
print("Las notas ingresadas son:")

# Recorrer el arreglo para mostrar cada nota
for i in range(len(notas)):
    print(f"La nota {i + 1} es: {notas[i]}")

# Calcular el promedio de las notas
promedio = suma / len(notas)

# Mostrar la suma y el promedio
print("La suma de las notas es:", suma)
print("El promedio de las notas es:", promedio)