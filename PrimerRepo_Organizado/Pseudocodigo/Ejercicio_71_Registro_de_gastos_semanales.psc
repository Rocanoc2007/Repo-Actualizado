Algoritmo Registro de gastos semanales de transporte
Inicio
	//Definición de variables
	total, promedio, mayorGasto, menorGasto como real
	i, cont, diaMayor, diaMenor como entero
	Dimension transporte[7] como real
	//Inicialización de los contadores
	cont<-0, total<-0, i<-0, diaMayor<-0, diaMenor<-0
	//Llenado del arreglo
	Escribir "Ingrese su gasto diario"
	Para(i=0; i<7; i++)hacer
		hacer
			Leer transporte[i]
		Hasta (transporte[i] >= 0)//Límite
	FinPara
	//Total gastado en la semana
	Para(i=0; i<7; i++)hacer
		total<-total+transporte[i]
	FinPara
	//Promedio de la semana
	promedio<-total/7
	//Día con mayor gasto y menor gasto
	mayorGasto <- transporte[0]
	menorGasto <- transporte[0]
	Para(i=0; i<7; i++)hacer
		Si(transporte[i] > mayorGasto)entonces
			mayorGasto <- transporte[i]
			diaMayor <- i
		FinSi
		Si(transporte[i] < menorGasto)entonces
			menorGasto <- transporte[i]
			diaMenor <- i
		FinSi
		//Días en los que superó el promedio
		Si(transporte[i] > promedio)entonces
			cont++
		FinSi
	FinPara
	//Presentación del arreglo
	Para(i=0; i<7; i++)hacer
		Escribir transporte[i]
	FinPara
	//Presentación de resultados
	Escribir "El total es:",total
	Escribir "El promedio semanal es:",promedio
	Escribir "El mayor gasto fue de:",mayorGasto
	Escribir "El día fue:",diaMayor+1
	Escribir "El menor gasto fue:",menorGasto
	Escribir "El día fue:",diaMenor+1
	Escribir "Superó el promedio un total de:",cont
	//Consejo por si gasta más de 20 dólares
	Si(total > 20)entonces
		Escribir "No gastes en cosas innecesarias"
	FinSi
Fin