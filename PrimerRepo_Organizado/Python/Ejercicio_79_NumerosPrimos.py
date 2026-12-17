
# Definición de los arreglos
numeros = [0] * 10
primos = [0] * 10

# Inicialización de los contadores
cont = 0
suma = 0

# Llenado del arreglo
for i in range(0, 10):
    while True:
        print("Ingrese el número", i + 1)
        numeros[i] = int(input())
        if numeros[i] > 0:
            break

# Determinar cuáles números son primos
# Se guarda 1 si es primo y 0 si no es primo
for i in range(0, 10):
    primos[i] = 0
    if numeros[i] > 1:
        primos[i] = 1
        for j in range(2, numeros[i]):
            if numeros[i] % j == 0:
                primos[i] = 0
                break

# Contar y sumar los números primos
for i in range(0, 10):
    if primos[i] == 1:
        cont += 1
        suma = suma + numeros[i]

# Mostrar los números primos y sus posiciones
print("Números primos encontrados:")
for i in range(0, 10):
    if primos[i] == 1:
        print("Número:", numeros[i], "Posición:", i + 1)
if cont == 0:
    print("No se encontraron números primos")

# Presentación de resultados
print("Cantidad de números primos:", cont)
print("La suma de los números primos es:", suma)

# Determinar si la mayoría son primos
if cont > 5:
    print("La mayoría de los números son primos")
else:
    print("No hay mayoría de números primos")