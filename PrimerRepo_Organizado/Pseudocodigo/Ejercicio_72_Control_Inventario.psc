Algoritmo Control de inventario de un minimarket
Inicio
    // Definición de variables
    i, cont, mayorStock, menorStock, productoMayor, productoMenor, total como entero
    promedio como real
    Dimension stock[8] como entero

    // Inicialización de los contadores
    total <- 0
    cont <- 0
    productoMayor <- 0
    productoMenor <- 0

    // Llenado del arreglo
    Para(i=0; i<8; i++)hacer
        hacer
            Escribir "Ingrese el stock del producto", i + 1
            Leer stock[i]
        Hasta (stock[i] >= 0)
    FinPara
    // Cálculo del stock total
    Para(i=0; i<8; i++)hacer
        total <- total + stock[i]
    FinPara
    // Promedio de stock por producto
    promedio <- total / 8.0

    // Producto con mayor y menor stock
    mayorStock <- stock[0]
    menorStock <- stock[0]
    Para(i=0; i<8; i++)hacer
        Si(stock[i] > mayorStock)entonces
            mayorStock <- stock[i]
            productoMayor <- i
        FinSi
        Si(stock[i] < menorStock)entonces
            menorStock <- stock[i]
            productoMenor <- i
        FinSi
    FinPara
    // Contar los productos con stock bajo
    Para(i=0; i<8; i++)hacer
        Si(stock[i] < 5)entonces
            cont++
        FinSi
    FinPara
    // Listado de productos que necesitan reposición
    Escribir "Productos que necesitan reposición:"
    Para(i=0; i<8; i++)hacer
        Si(stock[i] < 5)entonces
            Escribir "Producto", i + 1, "Stock:", stock[i]
        FinSi
    FinPara
    Si(cont = 0)entonces
        Escribir "Ningún producto necesita reposición"
    FinSi
    // Presentación de resultados
    Escribir "El stock total es:", total
    Escribir "El promedio por producto es:", promedio
    Escribir "El mayor stock es:", mayorStock
    Escribir "El producto fue:", productoMayor + 1
    Escribir "El menor stock es:", menorStock
    Escribir "El producto fue:", productoMenor + 1
    Escribir "Productos con stock bajo:", cont
Fin