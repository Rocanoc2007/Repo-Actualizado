# Definición del arreglo
notas = [0.0] * 15

# Inicialización de los contadores
sumaInicial = 0
sumaFinal = 0
contRecuperacion = 0
contAprobados = 0

# Llenado del arreglo
for i in range(0, 15):
    while True:
        print("Ingrese la nota del estudiante", i + 1)
        notas[i] = float(input())
        if notas[i] >= 0 and notas[i] <= 10:
            break

# Cálculo del promedio inicial
for i in range(0, 15):
    sumaInicial = sumaInicial + notas[i]
promedioInicial = sumaInicial / 15.0

# Identificar y contar estudiantes que deben recuperación
print("Estudiantes que deben recuperación:")
for i in range(0, 15):
    if notas[i] < 7:
        contRecuperacion += 1
        print("Estudiante", i + 1, "Nota:", notas[i])
if contRecuperacion == 0:
    print("Ningún estudiante debe recuperación")

# Ingreso de las notas de recuperación
for i in range(0, 15):
    if notas[i] < 7:
        while True:
            print("Ingrese la nota de recuperación del estudiante", i + 1)
            notaRecuperacion = float(input())
            if notaRecuperacion >= 0 and notaRecuperacion <= 10:
                break
        # Reemplazar la nota solo si es mayor
        if notaRecuperacion > notas[i]:
            notas[i] = notaRecuperacion

# Cálculo del promedio final
for i in range(0, 15):
    sumaFinal = sumaFinal + notas[i]
promedioFinal = sumaFinal / 15.0

# Contar estudiantes aprobados después de la recuperación
for i in range(0, 15):
    if notas[i] >= 7:
        contAprobados += 1

# Presentación de resultados
print("El promedio inicial es:", promedioInicial)
print("Estudiantes que deben recuperación:", contRecuperacion)
print("El promedio final es:", promedioFinal)
print("Estudiantes aprobados después de la recuperación:", contAprobados)