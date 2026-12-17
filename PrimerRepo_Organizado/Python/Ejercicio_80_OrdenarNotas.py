# Definición del arreglo
notas = [0.0] * 8

# Llenado del arreglo
for i in range(0, 8):
    while True:
        print("Ingrese la nota del estudiante", i + 1)
        notas[i] = float(input())
        if notas[i] >= 0 and notas[i] <= 10:
            break

# Ordenar las notas de menor a mayor mediante burbuja
for i in range(0, 7):
    for j in range(0, 7 - i):
        if notas[j] > notas[j + 1]:
            aux = notas[j]
            notas[j] = notas[j + 1]
            notas[j + 1] = aux

# Presentación del arreglo ordenado
print("Notas ordenadas de menor a mayor:")
for i in range(0, 8):
    print(notas[i])

# Cálculo de la mediana
mediana = (notas[3] + notas[4]) / 2.0

# Nota mínima, máxima y diferencia
menorNota = notas[0]
mayorNota = notas[7]
diferencia = mayorNota - menorNota

# Presentación de resultados
print("La mediana es:", mediana)
print("La nota más baja es:", menorNota)
print("La nota más alta es:", mayorNota)
print("La diferencia entre las notas es:", diferencia)