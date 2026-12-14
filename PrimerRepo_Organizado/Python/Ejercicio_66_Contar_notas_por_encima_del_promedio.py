cont = 0
suma = 0
notas = []

# Ingresar la cantidad de notas
n = int(input("Ingrese la cantidad de notas: "))

# Ingresar y sumar las notas
for i in range(n):
    notas.append(float(input(f"Ingrese la nota {i+1}: ")))
    suma = suma + notas[i]

# Calcular el promedio del grupo
promedio = suma / n

# Contar las notas superiores al promedio
for i in range(n):
    if notas[i] > promedio:
        cont = cont + 1

# Mostrar los resultados
print("Promedio del grupo:", promedio)
print("Notas por encima del promedio:", cont)