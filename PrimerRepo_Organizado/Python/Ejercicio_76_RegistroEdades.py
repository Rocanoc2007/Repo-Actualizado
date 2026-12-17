# Definición de los arreglos
edades = [0] * 20
frecuencias = [0] * 26

# Inicialización de los contadores
total = 0
contMenores = 0
contMedios = 0
contMayores = 0

# Llenado del arreglo de frecuencias con ceros
for i in range(0, 26):
    frecuencias[i] = 0

# Llenado del arreglo de edades
for i in range(0, 20):
    while True:
        print("Ingrese la edad del estudiante", i + 1)
        edades[i] = int(input())
        if edades[i] >= 15 and edades[i] <= 40:
            break

# Cálculo de la edad promedio
for i in range(0, 20):
    total = total + edades[i]
promedio = total / 20.0

# Contar estudiantes por rangos de edad
for i in range(0, 20):
    if edades[i] < 18:
        contMenores += 1
    else:
        if edades[i] <= 25:
            contMedios += 1
        else:
            contMayores += 1

# Contar las repeticiones de cada edad
# La edad 15 ocupa la posición 0 y la edad 40 la posición 25
for i in range(0, 20):
    frecuencias[edades[i] - 15] += 1

# Buscar la edad que más se repite
mayorFrecuencia = frecuencias[0]
moda = 15
for i in range(0, 26):
    if frecuencias[i] > mayorFrecuencia:
        mayorFrecuencia = frecuencias[i]
        moda = i + 15

# Presentación de resultados
print("La edad promedio es:", promedio)
print("Menores de 18 años:", contMenores)
print("Entre 18 y 25 años:", contMedios)
print("Mayores de 25 años:", contMayores)
print("La edad que más se repite es:", moda)
print("Número de repeticiones:", mayorFrecuencia)