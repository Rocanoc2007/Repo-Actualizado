# Definición del arreglo
notas = [0.0] * 10

# Inicialización de los contadores
total = 0
aprobados = 0
reprobados = 0

# Llenado del arreglo
for i in range(0, 10):
    while True:
        print("Ingrese la nota del estudiante", i + 1)
        notas[i] = float(input())
        if notas[i] >= 0 and notas[i] <= 10:
            break

# Cálculo del promedio
for i in range(0, 10):
    total = total + notas[i]
promedio = total / 10.0

# Identificar la nota máxima y mínima
mayorNota = notas[0]
menorNota = notas[0]
for i in range(0, 10):
    if notas[i] > mayorNota:
        mayorNota = notas[i]
    if notas[i] < menorNota:
        menorNota = notas[i]

# Cálculo del rango de notas
rango = mayorNota - menorNota

# Contar estudiantes aprobados y reprobados
for i in range(0, 10):
    if notas[i] >= 7:
        aprobados += 1
    else:
        reprobados += 1

# Porcentaje de aprobación
porcentaje = aprobados * 100.0 / 10

# Presentación de resultados
print("El promedio es:", promedio)
print("La nota máxima es:", mayorNota)
print("La nota mínima es:", menorNota)
print("El rango de notas es:", rango)
print("Estudiantes aprobados:", aprobados)
print("Estudiantes reprobados:", reprobados)
print("El porcentaje de aprobación es:", porcentaje, "%")

# Clasificación del rendimiento
if porcentaje > 80:
    print("Rendimiento alto")
else:
    if porcentaje >= 50:
        print("Rendimiento medio")
    else:
        print("Rendimiento bajo")