# Definición de los arreglos
precios = [0.0] * 7
preciosFinales = [0.0] * 7

# Inicialización de los contadores
totalOriginal = 0
totalFinal = 0
cont = 0

# Llenado del arreglo de precios originales
for i in range(0, 7):
    while True:
        print("Ingrese el precio del producto", i + 1)
        precios[i] = float(input())
        if precios[i] >= 0:
            break

# Llenado del arreglo de precios finales
for i in range(0, 7):
    if precios[i] > 15:
        preciosFinales[i] = precios[i] - precios[i] * 0.10
    else:
        preciosFinales[i] = precios[i]

# Cálculo del total original
for i in range(0, 7):
    totalOriginal = totalOriginal + precios[i]

# Cálculo del total con descuentos
for i in range(0, 7):
    totalFinal = totalFinal + preciosFinales[i]

# Contar los productos que recibieron descuento
for i in range(0, 7):
    if precios[i] > 15:
        cont += 1

# Cálculo del ahorro total
ahorro = totalOriginal - totalFinal

# Presentación de los precios originales y finales
for i in range(0, 7):
    print("Producto", i + 1, "Precio original:", precios[i], "Precio final:", preciosFinales[i])

# Presentación de resultados
print("El total original es:", totalOriginal)
print("El total con descuentos es:", totalFinal)
print("Productos que recibieron descuento:", cont)
print("El ahorro total es:", ahorro)