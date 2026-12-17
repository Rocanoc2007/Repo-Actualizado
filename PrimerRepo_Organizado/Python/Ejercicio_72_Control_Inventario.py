# Definición del arreglo
stock = [0] * 8

# Inicialización de los contadores
total = 0
cont = 0
productoMayor = 0
productoMenor = 0

# Llenado del arreglo
for i in range(0, 8):
    while True:
        print("Ingrese el stock del producto", i + 1)
        stock[i] = int(input())
        if stock[i] >= 0:
            break

# Cálculo del stock total
for i in range(0, 8):
    total = total + stock[i]

# Promedio de stock por producto
promedio = total / 8.0

# Producto con mayor y menor stock
mayorStock = stock[0]
menorStock = stock[0]
for i in range(0, 8):
    if stock[i] > mayorStock:
        mayorStock = stock[i]
        productoMayor = i
    if stock[i] < menorStock:
        menorStock = stock[i]
        productoMenor = i

# Contar los productos con stock bajo
for i in range(0, 8):
    if stock[i] < 5:
        cont += 1

# Listado de productos que necesitan reposición
print("Productos que necesitan reposición:")
for i in range(0, 8):
    if stock[i] < 5:
        print("Producto", i + 1, "Stock:", stock[i])
if cont == 0:
    print("Ningún producto necesita reposición")

# Presentación de resultados
print("El stock total es:", total)
print("El promedio por producto es:", promedio)
print("El mayor stock es:", mayorStock)
print("El producto fue:", productoMayor + 1)
print("El menor stock es:", menorStock)
print("El producto fue:", productoMenor + 1)
print("Productos con stock bajo:", cont)