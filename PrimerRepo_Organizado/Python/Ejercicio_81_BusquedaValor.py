# Definición del arreglo
numeros = [0] * 12

# Inicialización del contador
cont = 0

# Llenado del arreglo
for i in range(0, 12):
    print("Ingrese el número", i + 1)
    numeros[i] = int(input())

# Solicitud del número a buscar
print("Ingrese el número que desea buscar")
buscar = int(input())

# Contar las repeticiones del número buscado
for i in range(0, 12):
    if numeros[i] == buscar:
        cont += 1

# Mostrar las posiciones donde aparece el número
if cont > 0:
    print("El número se encuentra en las posiciones:")
    for i in range(0, 12):
        if numeros[i] == buscar:
            print(i + 1)
else:
    print("El número no existe en el arreglo")

# Cálculo del porcentaje de aparición
porcentaje = cont * 100.0 / 12

# Presentación de resultados
print("El número aparece un total de:", cont, "veces")
print("El porcentaje de aparición es:", porcentaje, "%")