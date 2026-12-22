# Respuestas

**Estudiante:**

## Desafío 1: Casos de prueba
Autor: John Fernandez Reyes

1. Casos de Pruebas

Caso de Prueba	Descripción
CP-01: La duración debe estar entre 0 y 1440 minutos; otro valor lanza IllegalArgumentException.
CP-02: Las estadías de hasta 15 minutos no pagan.
CP-03: Las demás estadías pagan todo su tiempo, por hora o fracción: CAR $1.200, MOTORCYCLE $600 y PICKUP $1.500.
CP-04: Un tipo de vehículo distinto de CAR, MOTORCYCLE o PICKUP lanza IllegalArgumentException.
CP-05: Tope diario de 8 horas, CAR $9.600, MOTORCYCLE $4.800 y PICKUP $12.000.	
CP-06:	El fin de semana se aplica un recargo de 20 %.
CP-07:	El recargo de fin de semana se aplica después del tope.
CP-08: Una estadía gratuita en fin de semana sigue costando $0.

2. Datos para probar caso  
Caso de Prueba	Dato requerido n	  Resultado esperado 
CP-01:			-1, CAR, false        IllegalArgumentException
CP-02:			15, CAR, false        $0  
CP-03:			60, CAR, false        $1.200
CP-04:			60, null, false       IllegalArgumentException
CP-05:			420, CAR, false       $8.400
CP-06:			90, MOTORCYCLE, true  $1.440
CP-07:			481, MOTORCYCLE, true $5.760
CP-08:			16, CAR, true         $1440


tuve problemas, por lo que esta a medias (dio un error).

![alt text](image.png)
![alt text](image-1.png)


## Desafío 2: Caja blanca



## Desafío 3: Convenios con TDD

## Desafío 4: Calidad con SonarQube
