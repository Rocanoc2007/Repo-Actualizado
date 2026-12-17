# Definición del arreglo
notas = [0.0] * 10

# Inicialización de los contadores
total = 0
contInvalidas = 0
contCorrecciones = 0

# Llenado del arreglo sin validación inicial
for i in range(0, 10):
    print("Ingrese la nota del estudiante", i + 1)
    notas[i] = float(input())

# Contar las notas inválidas
for i in range(0, 10):
    if notas[i] < 0 or notas[i] > 10:
        contInvalidas += 1

# Corrección únicamente de las notas inválidas
for i in range(0, 10):
    while notas[i] < 0 or notas[i] > 10:
        print("Corrija la nota del estudiante", i + 1)
        notas[i] = float(input())
        contCorrecciones += 1

# Cálculo del promedio final
for i in range(0, 10):
    total = total + notas[i]
promedio = total / 10.0

# Presentación del arreglo corregido
print("Notas después de la corrección:")
for i in range(0, 10):
    print(notas[i])

# Presentación de resultados
print("Notas inicialmente inválidas:", contInvalidas)
print("Total de ingresos de corrección:", contCorrecciones)
print("El promedio final es:", promedio)