# Definición del arreglo
temperaturas = [0.0] * 10
# Inicialización de los contadores
total = 0
cont = 0
diaMayor = 0
diaMenor = 0

# Llenado del arreglo
for i in range(0, 10):
    print("Ingrese la temperatura del día", i + 1)
    temperaturas[i] = float(input())

# Suma de las temperaturas
for i in range(0, 10):
    total = total + temperaturas[i]

# Promedio de temperaturas
promedio = total / 10.0

# Día con mayor y menor temperatura
mayorTemp = temperaturas[0]
menorTemp = temperaturas[0]
for i in range(0, 10):
    if temperaturas[i] > mayorTemp:
        mayorTemp = temperaturas[i]
        diaMayor = i
    if temperaturas[i] < menorTemp:
        menorTemp = temperaturas[i]
        diaMenor = i

# Contar los días que superaron los 25 grados
for i in range(0, 10):
    if temperaturas[i] > 25:
        cont += 1

# Presentación de resultados
print("La temperatura promedio es:", promedio)
print("La temperatura más alta es:", mayorTemp)
print("El día fue:", diaMayor + 1)
print("La temperatura más baja es:", menorTemp)
print("El día fue:", diaMenor + 1)
print("Días con temperatura superior a 25 grados:", cont)

# Clasificación del clima
if promedio > 25:
    print("Clima caluroso")
else:
    if promedio >= 20:
        print("Clima templado")
    else:
        print("Clima fresco")