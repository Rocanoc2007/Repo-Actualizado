nombres = []

# Ingresar la cantidad de estudiantes
n = int(input("Ingrese la cantidad de estudiantes: "))

# Ingresar los nombres
for i in range(n):
    nombres.append(input(f"Ingrese el nombre del estudiante {i+1}: "))

# Invertir el orden del arreglo
for i in range(n // 2):
    aux = nombres[i]
    nombres[i] = nombres[n-i-1]
    nombres[n-i-1] = aux

# Mostrar el arreglo invertido
print("Nombres en orden invertido:")

for i in range(n):
    print(nombres[i])