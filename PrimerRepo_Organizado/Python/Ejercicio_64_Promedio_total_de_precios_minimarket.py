suma = 0
precios = []

# Ingresar la cantidad de productos
n = int(input("Ingrese la cantidad de productos: "))

# Ingresar y acumular los precios
for i in range(n):
    precio = float(input(f"Ingrese el precio del producto {i+1}: "))
    precios.append(precio)
    suma = suma + precios[i]

# Calcular el promedio
promedio = suma / n

# Mostrar los resultados
print("Precio total: $", round(suma, 2))
print("Promedio de precios: $", round(promedio, 2))