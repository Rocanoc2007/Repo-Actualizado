# Definición de los arreglos
temperaturas = [0.0] * 9
promedios = [0.0] * 7

# Inicialización de los contadores
total = 0
cont = 0
diaMayor = 0

# Llenado del arreglo de temperaturas
for i in range(0, 9):
    print("Ingrese la temperatura del día", i + 1)
    temperaturas[i] = float(input())

# Cálculo de los promedios móviles de tres días
for i in range(0, 7):
    promedios[i] = (temperaturas[i] + temperaturas[i + 1] + temperaturas[i + 2]) / 3.0

# Presentación de los promedios móviles
for i in range(0, 7):
    print("Promedio de los días", i + 1, i + 2, i + 3, ":", promedios[i])

# Identificar el promedio móvil más alto
mayorPromedio = promedios[0]
for i in range(0, 7):
    if promedios[i] > mayorPromedio:
        mayorPromedio = promedios[i]
        diaMayor = i

# Cálculo del promedio general
for i in range(0, 9):
    total = total + temperaturas[i]
promedioGeneral = total / 9.0

# Contar promedios móviles que superaron el promedio general
for i in range(0, 7):
    if promedios[i] > promedioGeneral:
        cont += 1

# Presentación de resultados
print("El promedio móvil más alto es:", mayorPromedio)
print("Corresponde a los días:", diaMayor + 1, diaMayor + 2, diaMayor + 3)
print("El promedio general es:", promedioGeneral)
print("Promedios móviles que superaron el promedio general:", cont)