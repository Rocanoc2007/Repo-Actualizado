# Definición de variables
transporte = [0.0] * 7

# Inicialización de los contadores
cont = 0
total = 0
i = 0
diaMayor = 0
diaMenor = 0
# Llenado del arreglo
print("Ingrese su gasto diario")

for i in range(0, 7):
    while True:
        transporte[i] = float(input("Ingrese el gasto del día " + str(i + 1) + ": "))
        if transporte[i] >= 0:
            break
# Total gastado en la semana
for i in range(7):
    total = total + transporte[i]

# Promedio de la semana
promedio = total / 7

# Día con mayor gasto y menor gasto
mayorGasto = transporte[0]
menorGasto = transporte[0]

for i in range(7):
    if transporte[i] > mayorGasto:
        mayorGasto = transporte[i]
        diaMayor = i

    if transporte[i] < menorGasto:
        menorGasto = transporte[i]
        diaMenor = i

    # Días en los que superó el promedio
    if transporte[i] > promedio:
        cont += 1

# Presentación del arreglo
for i in range(7):
    print(transporte[i])

# Presentación de resultados
print("El total es:", total)
print("El promedio semanal es:", promedio)
print("El mayor gasto fue de:", mayorGasto)
print("El día fue:", diaMayor + 1)
print("El menor gasto fue:", menorGasto)
print("El día fue:", diaMenor + 1)
print("Superó el promedio un total de:", cont)

# Consejo por si gasta más de 20 dólares
if total > 20:
    print("No gastes en cosas innecesarias")