# Definición del arreglo
asistencias = [0] * 10

# Inicialización de los contadores
total = 0
contPerfecta = 0
contFaltas = 0
estudianteMayor = 0
estudianteMenor = 0

# Llenado del arreglo
for i in range(0, 10):
    while True:
        print("Ingrese el total de asistencias del estudiante", i + 1)
        asistencias[i] = int(input())
        if asistencias[i] >= 0 and asistencias[i] <= 5:
            break

# Cálculo del total de asistencias
for i in range(0, 10):
    total = total + asistencias[i]

# Promedio y porcentaje de asistencia del grupo
promedio = total / 10.0
porcentaje = promedio * 100 / 5

# Contar asistencias perfectas y más de dos faltas
for i in range(0, 10):
    if asistencias[i] == 5:
        contPerfecta += 1
    if 5 - asistencias[i] > 2:
        contFaltas += 1

# Estudiante con mayor y menor asistencia
mayorAsistencia = asistencias[0]
menorAsistencia = asistencias[0]
for i in range(0, 10):
    if asistencias[i] > mayorAsistencia:
        mayorAsistencia = asistencias[i]
        estudianteMayor = i
    if asistencias[i] < menorAsistencia:
        menorAsistencia = asistencias[i]
        estudianteMenor = i

# Presentación de resultados
print("El promedio de asistencias es:", promedio)
print("El porcentaje de asistencia del grupo es:", porcentaje, "%")
print("Estudiantes con asistencia perfecta:", contPerfecta)
print("Estudiantes con más de dos faltas:", contFaltas)
print("La mayor asistencia fue:", mayorAsistencia)
print("El estudiante fue:", estudianteMayor + 1)
print("La menor asistencia fue:", menorAsistencia)
print("El estudiante fue:", estudianteMenor + 1)

# Mensaje si el porcentaje es menor al 70 por ciento
if porcentaje < 70:
    print("Se recomienda mejorar la asistencia del grupo")