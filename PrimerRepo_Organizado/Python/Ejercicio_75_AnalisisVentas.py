# Definición del arreglo
ventas = [0.0] * 6

# Inicialización de los contadores
total = 0
cont = 0
diaMayor = 0
diaMenor = 0

# Llenado del arreglo
for i in range(0, 6):
    while True:
        print("Ingrese la venta del día", i + 1)
        ventas[i] = float(input())
        if ventas[i] >= 0:
            break

# Cálculo del total de ventas
for i in range(0, 6):
    total = total + ventas[i]

# Promedio de ventas
promedio = total / 6.0

# Día de mayor y menor venta
mayorVenta = ventas[0]
menorVenta = ventas[0]
for i in range(0, 6):
    if ventas[i] > mayorVenta:
        mayorVenta = ventas[i]
        diaMayor = i
    if ventas[i] < menorVenta:
        menorVenta = ventas[i]
        diaMenor = i

# Contar los días que superaron los 100 dólares
for i in range(0, 6):
    if ventas[i] > 100:
        cont += 1

# Porcentaje de días que superaron la meta
porcentaje = cont * 100.0 / 6

# Presentación de resultados
print("El total de ventas es:", total)
print("El promedio diario es:", promedio)
print("La mayor venta fue de:", mayorVenta)
print("El día fue:", diaMayor + 1)
print("La menor venta fue de:", menorVenta)
print("El día fue:", diaMenor + 1)
print("Días que superaron los 100 dólares:", cont)
print("El porcentaje de días que superaron la meta es:", porcentaje, "%")